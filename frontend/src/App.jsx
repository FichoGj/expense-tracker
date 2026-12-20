import { useEffect, useState } from 'react';
import * as api from './api';
import { todayIso } from './format';
import MonthlySummary from './components/MonthlySummary';
import ExpenseForm from './components/ExpenseForm';
import ExpenseTable from './components/ExpenseTable';

export default function App() {
  const [month, setMonth] = useState(todayIso().slice(0, 7));
  const [categories, setCategories] = useState([]);
  const [expenses, setExpenses] = useState([]);
  const [summary, setSummary] = useState([]);
  const [editing, setEditing] = useState(null);
  const [error, setError] = useState(null);

  const reload = async () => {
    try {
      const [cats, list, sum] = await Promise.all([
        api.getCategories(),
        api.getExpenses(month),
        api.getSummary(month),
      ]);
      setCategories(cats);
      setExpenses(list);
      setSummary(sum);
      setError(null);
    } catch (e) {
      setError('Серверот не е достапен (' + e.message + ')');
    }
  };

  useEffect(() => {
    reload();
  }, [month]);

  const handleSave = async (data) => {
    try {
      if (editing) {
        await api.updateExpense(editing.id, data);
      } else {
        await api.createExpense(data);
      }
      setEditing(null);
      await reload();
    } catch (e) {
      setError(e.message);
    }
  };

  const handleDelete = async (expense) => {
    if (!window.confirm(`Избриши „${expense.title}“?`)) return;
    await api.deleteExpense(expense.id);
    await reload();
  };

  return (
    <div className="container">
      <header>
        <h1>Трошоци</h1>
        <input type="month" value={month} onChange={(e) => setMonth(e.target.value)} />
      </header>

      {error && <div className="error">{error}</div>}

      <MonthlySummary items={summary} />
      <ExpenseForm
        categories={categories}
        editing={editing}
        onSave={handleSave}
        onCancel={() => setEditing(null)}
      />
      <ExpenseTable expenses={expenses} onEdit={setEditing} onDelete={handleDelete} />
    </div>
  );
}
