import { Link } from 'react-router-dom';
import Logo from './Logo';

export default function Footer() {
  return (
    <footer className="bg-white border-t py-10" style={{ borderColor: 'var(--color-border)' }}>
      <div className="max-w-6xl mx-auto px-6 flex flex-col md:flex-row items-center justify-between gap-4">
        <div className="flex items-center gap-2">
          <Logo variant="light" size="sm" />
          <span className="text-sm" style={{ color: 'var(--color-text-subtle)' }}>
            — Digital Health & Appointment Management System
          </span>
        </div>
        <div className="flex items-center gap-6">
          {['Features', 'How it works', 'Doctors', 'FAQ'].map(label => (
            <a key={label} href={`#${label.toLowerCase().replace(/ /g, '-')}`}
               className="text-xs font-medium" style={{ color: 'var(--color-text-muted)' }}>
              {label}
            </a>
          ))}
          <Link to="/login" className="text-xs font-medium" style={{ color: 'var(--color-text-muted)' }}>
            Sign in
          </Link>
        </div>
        <p className="text-xs" style={{ color: 'var(--color-text-subtle)' }}>
          © {new Date().getFullYear()} DHAMS. All rights reserved.
        </p>
      </div>
    </footer>
  );
}
