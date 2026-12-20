import { useEffect, useState } from 'react';
import { todayIso } from '../format';

const emptyForm = () => ({ title: '', amount: '', categoryId: '', spentOn: todayIso() });

export default function ExpenseForm({ categories, editing, onSave, onCancel }) {
  const [form, setForm] = useState(emptyForm());

  useEffect(() => {
    if (editing) {
      setForm({
        title: editing.title,
        amount: editing.amount,
        categoryId: editing.categoryId ?? '',
        spentOn: editing.spentOn,
      });
    } else {
      setForm(emptyForm());
    }
  }, [editing]);

  const change = (field) => (e) => setForm({ ...form, [field]: e.target.value });

  const submit = async (e) => {
    e.preventDefault();
    await onSave({
      title: form.title,
      amount: Number(form.amount),
      categoryId: form.categoryId ? Number(form.categoryId) : null,
      spentOn: form.spentOn || null,
    });
    if (!editing) setForm(emptyForm());
  };

  return (
    <section className="card">
      <h2>{editing ? 'Измени трошок' : 'Нов трошок'}</h2>
      <form className="form" onSubmit={submit}>
        <input className="grow" placeholder="Опис" value={form.title} onChange={change('title')} required />
        <input type="number" step="0.01" min="0.01" placeholder="Износ" value={form.amount} onChange={change('amount')} required />
        <select value={form.categoryId} onChange={change('categoryId')}>
          <option value="">Без категорија</option>
          {categories.map((c) => (
            <option key={c.id} value={c.id}>{c.name}</option>
          ))}
        </select>
        <input type="date" value={form.spentOn} onChange={change('spentOn')} />
        <button type="submit">{editing ? 'Зачувај' : 'Додади'}</button>
        {editing && <button type="button" className="secondary" onClick={onCancel}>Откажи</button>}
      </form>
    </section>
  );
}
