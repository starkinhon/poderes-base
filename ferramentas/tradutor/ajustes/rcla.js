// O kit roubado leva os mesmos números do dono dele.
module.exports = require('./cla.js').filter(x => !x[0].startsWith('fim/'));
