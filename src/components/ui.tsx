"use client";
import type { ButtonHTMLAttributes, InputHTMLAttributes, SelectHTMLAttributes, TextareaHTMLAttributes } from "react";
export function Button({ className = "", variant = "primary", ...props }: ButtonHTMLAttributes<HTMLButtonElement> & { variant?: "primary" | "secondary" | "danger" }) {
  return <button className={`btn btn-${variant} ${className}`} {...props} />;
}
export function Input(props: InputHTMLAttributes<HTMLInputElement>) {
  return <input className={`field ${props.className || ""}`} {...props} />;
}
export function Select(props: SelectHTMLAttributes<HTMLSelectElement>) {
  return <select className={`field ${props.className || ""}`} {...props} />;
}
export function Textarea(props: TextareaHTMLAttributes<HTMLTextAreaElement>) {
  return <textarea className={`field textarea ${props.className || ""}`} {...props} />;
}
export function Spinner() { return <span className="spinner" aria-label="Loading" />; }
export function EmptyState({ title, detail }: { title: string; detail: string }) {
  return <div className="empty"><span className="empty-icon">✦</span><strong>{title}</strong><p>{detail}</p></div>;
}