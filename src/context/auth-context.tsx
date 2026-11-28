"use client";

import { createContext, useCallback, useContext, useEffect, useMemo, useState } from "react";
import api, { apiData } from "@/lib/api";
import type { AuthResponse, AuthUser, UserRole } from "@/types";

interface AuthContextValue {
  user: AuthUser | null;
  ready: boolean;
  login: (email: string, password: string) => Promise<AuthUser>;
  register: (email: string, password: string) => Promise<AuthUser>;
  logout: () => void;
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined);
const TOKEN_KEY = "clinicalflow_token";
const USER_KEY = "clinicalflow_user";

function isRole(value: unknown): value is UserRole {
  return value === "ADMIN" || value === "DOCTOR" || value === "RECEPTIONIST";
}

export function AuthProvider({ children }: { children: React.ReactNode }) {
  const [user, setUser] = useState<AuthUser | null>(null);
  const [ready, setReady] = useState(false);

  useEffect(() => {
    const timer = window.setTimeout(() => {
      try {
        const token = localStorage.getItem(TOKEN_KEY);
        const rawUser = localStorage.getItem(USER_KEY);
        if (token && rawUser) {
          const parsed = JSON.parse(rawUser) as AuthUser;
          if (parsed.email && isRole(parsed.role)) setUser(parsed);
          else {
            localStorage.removeItem(TOKEN_KEY);
            localStorage.removeItem(USER_KEY);
          }
        }
      } catch {
        localStorage.removeItem(TOKEN_KEY);
        localStorage.removeItem(USER_KEY);
      } finally {
        setReady(true);
      }
    }, 0);

    return () => window.clearTimeout(timer);
  }, []);

  const persist = useCallback((result: AuthResponse) => {
    const nextUser: AuthUser = { email: result.email, role: result.role };
    localStorage.setItem(TOKEN_KEY, result.accessToken);
    localStorage.setItem(USER_KEY, JSON.stringify(nextUser));
    setUser(nextUser);
    return nextUser;
  }, []);

  const login = useCallback(async (email: string, password: string) => {
    const result = await apiData<AuthResponse>(api.post("/auth/login", { email, password }));
    return persist(result);
  }, [persist]);

  const register = useCallback(async (email: string, password: string) => {
    const result = await apiData<AuthResponse>(api.post("/auth/register", { email, password }));
    return persist(result);
  }, [persist]);

  const logout = useCallback(() => {
    localStorage.removeItem(TOKEN_KEY);
    localStorage.removeItem(USER_KEY);
    setUser(null);
  }, []);

  const value = useMemo(() => ({ user, ready, login, register, logout }), [user, ready, login, register, logout]);
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const value = useContext(AuthContext);
  if (!value) throw new Error("useAuth must be used inside AuthProvider");
  return value;
}