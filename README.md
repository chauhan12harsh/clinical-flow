# ClinicalFlow Frontend

ClinicalFlow is a role-aware clinic workspace built with Next.js App Router, React, TypeScript, Tailwind CSS and Axios.

## Requirements
- Node.js 20+
- npm
- ClinicalFlow Spring Boot API running locally on port 7000 (or configure another URL)

## Setup
1. Install dependencies: `npm install`
2. Copy `.env.example` to `.env.local`
3. Confirm `NEXT_PUBLIC_API_BASE_URL` points to your Spring Boot API.
4. Start the development server: `npm run dev`
5. Open http://localhost:3000

## Backend integration
The frontend uses the existing API response envelope `{ success, message, data }` and JWT bearer authentication.

- Authentication: `POST /auth/login`, `POST /auth/register`
- Doctors: `/doctors`
- Patients: `/patients`
- Encounters: `/encounters`
- Medications: `/medications`
- Prescriptions: `/prescriptions`

The API currently registers public accounts as DOCTOR. Doctor and receptionist account provisioning, account-to-doctor linking, deletion, and refresh-token/logout endpoints are not present in the current backend; the UI does not pretend those operations exist.

## Role access
- ADMIN: all available modules
- DOCTOR: encounters, medications and prescriptions
- RECEPTIONIST: patients and encounters

Role visibility follows the method-level authorization currently implemented by the backend. The API remains the source of truth for authorization.

## Validation
Run `npm run lint` and `npm run build` before deployment. Run `npm install` after dependency changes so npm updates the lockfile.
