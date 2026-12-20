export const formatMoney = (value) =>
  Number(value).toLocaleString('mk-MK', { maximumFractionDigits: 2 }) + ' ден.';

export const todayIso = () => new Date().toISOString().slice(0, 10);
