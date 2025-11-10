// 日期格式化
export function getLastDate() {
	var date = new Date();
	date.setTime(date.getTime()-24*60*60*1000);
	var y = date.getFullYear();
	var m =
	  date.getMonth() + 1 < 10
		? "0" + (date.getMonth() + 1)
		: date.getMonth() + 1;
	var d = date.getDate() < 10 ? "0" + date.getDate() : date.getDate();
	return y + "-" + m + "-" + d;
}

// 获取指定时间下一天的日期
export function getNextDate(date) {
	var date = new Date(date);
	date.setTime(date.getTime()+24*60*60*1000);
	var y = date.getFullYear();
	var m =
	  date.getMonth() + 1 < 10
		? "0" + (date.getMonth() + 1)
		: date.getMonth() + 1;
	var d = date.getDate() < 10 ? "0" + date.getDate() : date.getDate();
	return y + "-" + m + "-" + d;
}

// 获取需求格式的日期
export function getFormatDate (time, fmt) { // author: meizz
	var date = new Date(time);
	var o = {
		"M+": date.getMonth() + 1, // 月份
		"d+": date.getDate(), // 日
		"H+": date.getHours(), // 小时
		"m+": date.getMinutes(), // 分
		"s+": date.getSeconds(), // 秒
		"q+": Math.floor((date.getMonth() + 3) / 3), // 季度
		"S": date.getMilliseconds() // 毫秒
	};
	if (/(y+)/.test(fmt))
		fmt = fmt.replace(RegExp.$1, (date.getFullYear() + "").substr(4 - RegExp.$1.length));
	for (var k in o)
		if (new RegExp("(" + k + ")").test(fmt)) fmt = fmt.replace(RegExp.$1, (RegExp.$1.length == 1) ? (o[k]) : (("00" + o[k]).substr(("" + o[k]).length)));
			return fmt;
  }

  
  export function formatDate (fmt) {
	const date = new Date()
	const o = {
	  'Y+': date.getFullYear(),
	  'M+': date.getMonth() + 1, // 月
	  'D+': date.getDate(), // 日
	  'h+': date.getHours(), // 时
	  'm+': date.getMinutes(), // 分
	  's+': date.getSeconds(), // 秒
	  W: date.getDay() // 周
	}
	for (let k in o) {
	  if (new RegExp('(' + k + ')').test(fmt)) {
		fmt = fmt.replace(RegExp.$1, () => {
		  if (k === 'W') {
			// 星期几
			const week = ['日', '一', '二', '三', '四', '五', '六']
			return week[o[k]]
		  } else if (k === 'Y+' || RegExp.$1.length === 1) {
			// 年份 or 小于10不加0
			return o[k]
		  } else {
			return ('00' + o[k]).substr(('' + o[k]).length) // 小于10补位0
		  }
		})
	  }
	}
	return fmt
  }

  // 检查密码强度
  export function checkPasswordStrength(value) {
	let mode = 0;
	//正则表达式验证符合要求的
	if (value.length < 1) return mode;
	if (/\d/.test(value)) mode++; //数字
	if (/[a-z]/.test(value)) mode++; //小写
	if (/[A-Z]/.test(value)) mode++; //大写
	if (/\W/.test(value)) mode++; //特殊字符
	return mode;
}
