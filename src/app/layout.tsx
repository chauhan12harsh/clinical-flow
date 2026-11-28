import type { Metadata } from "next";
import { Geist } from "next/font/google";
import "./globals.css";
import Providers from "@/components/providers";
const geist = Geist({ variable: "--font-geist-sans", subsets: ["latin"] });
export const metadata: Metadata = {
  title: "ClinicalFlow | Care, connected",
  description: "A clear workspace for modern clinical teams.",
  icons: { icon: "/icon.svg", shortcut: "/icon.svg" },
};
export default function RootLayout({ children }: LayoutProps<"/">) {
  return <html lang="en" className={`${geist.variable} h-full antialiased`}><body className="min-h-full"><Providers>{children}</Providers></body></html>;
}