import { formatMoney } from '../format';

export default function ExpenseTable({ expenses, onEdit, onDelete }) {
  return (
    <section className="card">
      <h2>Листа</h2>
      {expenses.length === 0 ? (
        <p className="muted">Нема записи.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>Датум</th>
              <th>Опис</th>
              <th>Категорија</th>
              <th className="num">Износ</th>
              <th />
            </tr>
          </thead>
          <tbody>
            {expenses.map((e) => (
              <tr key={e.id}>
                <td>{e.spentOn}</td>
                <td>{e.title}</td>
                <td>
                  {e.categoryName && (
                    <span className="tag" style={{ background: e.categoryColor }}>{e.categoryName}</span>
                  )}
                </td>
                <td className="num">{formatMoney(e.amount)}</td>
                <td className="actions">
                  <button className="link" onClick={() => onEdit(e)}>Измени</button>
                  <button className="link danger" onClick={() => onDelete(e)}>Избриши</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </section>
  );
}
