Array.prototype.groupBy = function(fn) {
  const groups = new Map();
  for (const item of this) {
    const key = fn(item);
    if (!groups.has(key)) groups.set(key, []);
    groups.get(key).push(item);
  }
  return Object.fromEntries(groups);
};