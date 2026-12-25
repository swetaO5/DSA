var cancellable = function(fn, args, t) {
  fn(...args);
  let cancelled = false;
  const id = setInterval(() => {
    if (!cancelled) fn(...args);
  }, t);
  return () => {
    cancelled = true;
    clearInterval(id);
  };
};