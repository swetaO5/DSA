var cancellable = function(fn, args, t) {
  let cancelled = false;
  const id = setTimeout(() => {
    if (!cancelled) fn(...args);
  }, t);
  return () => {
    cancelled = true;
    clearTimeout(id);
  };
};