import { formatMoney } from '../format';

export default function MonthlySummary({ items }) {
  const total = items.reduce((sum, c) => sum + Number(c.total), 0);
  const used = items.filter((c) => Number(c.total) > 0);

  return (
    <section className="card">
      <h2>Вкупно: {formatMoney(total)}</h2>
      {used.length === 0 && <p className="muted">Нема трошоци за овој месец.</p>}
      {used.map((c) => (
        <div key={c.id} className="bar-row">
          <span>{c.name}</span>
          <div className="bar-track">
            <div className="bar" style={{ width: `${(c.total / total) * 100}%`, background: c.color }} />
          </div>
          <span className="num">{formatMoney(c.total)}</span>
        </div>
      ))}
    </section>
  );
}
