var promiseAll = function(functions) {
  return new Promise((resolve, reject) => {
    const results = new Array(functions.length);
    let completed = 0;
    functions.forEach((fn, index) => {
      Promise.resolve().then(fn).then(value => {
        results[index] = value;
        completed++;
        if (completed === functions.length) resolve(results);
      }, reject);
    });
  });
};