// T01-005 脚本内异常捕获
// 期望: success:false, error 包含 'intentional test error'
throw new Error('intentional test error');
