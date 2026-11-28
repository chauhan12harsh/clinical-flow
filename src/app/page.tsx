"use client";

import { useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import { useAuth } from "@/context/auth-context";
import { getApiError } from "@/lib/api";
import { Button, Input } from "@/components/ui";

export default function Home() {
  const router = useRouter();
  const { user, ready, login, register } = useAuth();
  const [mode, setMode] = useState<"login" | "register">("login");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [showPassword, setShowPassword] = useState(false);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  useEffect(() => { if (ready && user) router.replace("/dashboard"); }, [ready, user, router]);

  async function submit(event: React.FormEvent<HTMLFormElement>) {
    event.preventDefault(); setError(""); setLoading(true);
    try {
      if (mode === "login") await login(email.trim(), password);
      else await register(email.trim(), password);
      router.replace("/dashboard");
    } catch (err) { setError(getApiError(err)); }
    finally { setLoading(false); }
  }

  if (!ready || user) return <main className="auth-loading"><span className="spinner" /> Loading ClinicalFlow…</main>;

  return <main className="auth-page">
    <section className="auth-visual">
      <div className="brand brand-light"><span className="brand-mark">✳</span> clinicalflow</div>
      <div className="visual-copy"><span className="eyebrow">A BETTER WAY TO CARE</span><h1>Every detail of care, <em>in sync.</em></h1><p>One calm, connected workspace for the people who make better care happen.</p>
        <div className="visual-stat"><div className="stat-orbit">✚</div><div><strong>Care starts with clarity.</strong><span>Patients, clinicians and teams — together.</span></div></div>
      </div>
      <div className="visual-footer">CLINICALFLOW HEALTH SYSTEM <span>01 — 03</span></div>
    </section>
    <section className="auth-panel">
      <div className="auth-top"><span>Welcome to your workspace</span><span className="secure"><i /> Secure access</span></div>
      <div className="auth-card">
        <div className="mobile-brand brand"><span className="brand-mark">✳</span> clinicalflow</div>
        <span className="eyebrow">{mode === "login" ? "YOUR CLINICAL WORKSPACE" : "GET STARTED"}</span>
        <h2>{mode === "login" ? "Welcome back" : "Create your account"}</h2>
        <p className="auth-sub">{mode === "login" ? "Sign in to continue where your team left off." : "Create an account to access ClinicalFlow."}</p>
        <form onSubmit={submit} className="auth-form">
          <label>Email address</label><Input type="email" placeholder="you@clinic.com" value={email} onChange={e => setEmail(e.target.value)} required autoComplete="email" />
          <div className="password-label"><label>Password</label>{mode === "login" && <span>Minimum 8 characters</span>}</div>
          <div className="password-wrap"><Input type={showPassword ? "text" : "password"} placeholder="Enter your password" value={password} onChange={e => setPassword(e.target.value)} required minLength={8} autoComplete={mode === "login" ? "current-password" : "new-password"} /><button type="button" className="show-password" onClick={() => setShowPassword(v => !v)}>{showPassword ? "Hide" : "Show"}</button></div>
          {error && <div className="alert error">{error}</div>}
          <Button type="submit" disabled={loading}>{loading ? "Please wait…" : mode === "login" ? "Sign in" : "Create account"} <span>→</span></Button>
        </form>
        <div className="auth-switch">{mode === "login" ? "New to ClinicalFlow?" : "Already have an account?"} <button onClick={() => { setMode(mode === "login" ? "register" : "login"); setError(""); }}>{mode === "login" ? "Create an account" : "Sign in"}</button></div>
        {mode === "register" && <p className="register-note">New registrations are assigned the DOCTOR role by the current backend.</p>}
      </div>
      <div className="auth-bottom"><span>© 2026 ClinicalFlow</span><span>Designed for better care</span></div>
    </section>
  </main>;
}