import { STATS } from './landingData';

export default function StatsBar() {
  return (
    <div className="relative z-10 max-w-5xl mx-auto px-6" style={{ marginTop: '-64px' }}>
      <div className="grid grid-cols-2 md:grid-cols-4 rounded-2xl overflow-hidden shadow-xl border"
           style={{ backgroundColor: 'white', borderColor: 'var(--color-border)' }}>
        {STATS.map(({ value, label }, i) => (
          <div key={i}
               className={`reveal reveal-delay-${i + 1} text-center px-6 py-8 ${i < 3 ? 'border-r' : ''}`}
               style={{ borderColor: 'var(--color-border)' }}>
            <div className="text-3xl font-extrabold mb-1"
                 style={{ color: 'var(--color-primary-600)', fontFamily: 'var(--font-mono)' }}>
              {value}
            </div>
            <div className="text-sm" style={{ color: 'var(--color-text-muted)' }}>{label}</div>
          </div>
        ))}
      </div>
    </div>
  );
}
