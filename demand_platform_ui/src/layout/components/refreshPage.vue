<template>
  <div>
    <el-dialog :title="title" :visible.sync="open" width="400px" append-to-body :close-on-click-modal="false" :close-on-press-escape="false">
      <div align="center">
        <div>系统版本有更新，请尽快保存当前信息！将在</div>
        <br/>
        <div><span style="color: red; font-size: 20px; font-weight: bold;">{{closeTime}}</span>秒</div>
        <br/>
        <div>后刷新浏览器！</div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">立即刷新</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import axios from 'axios'

const packageData = require('../../../package.json')
// 设置axios不走缓存
axios.defaults.headers['Cache-Control'] = 'no-cache'

export default {
  name: 'RefreshPage',
  data() {
    return {
      // 定时器
      timer: null,
      notificationTimer: null,
      closeTime: 20,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
    };
  },
  beforeDestroy() {
    clearInterval(this.timer);
    this.timer = null;
    clearInterval(this.notificationTimer);
    this.notificationTimer = null;
  },
  mounted() {
    clearTimeout(this.timer); //清除延迟执行
    this.timer = setInterval(() => {
      this.checkVersion();
    }, 60000);
  },
  methods: {
    /** 检查版本，判断是否强制刷新 */
    checkVersion() {
      axios.get(`http://${window.location.host}/version.json`).then(res => {
        if (packageData.version !== res.data.version && res.data.must) {
          clearInterval(this.timer);
          this.reloadNotifier();
        }
      });
    },
    /** 部署更新强制刷新页面，前提是变更version.json和package.json中的版本号（两个要保持一致） */
    // 刷新逻辑
    reloadNotifier() {
      this.closeTime = 20;
      this.title = "系统提示";
      this.open = true;
      // 动态修改倒计时
      this.notificationTimer = setInterval(() => {
        this.overTimeOperate();
      }, 1000)
    },
    overTimeOperate() {
      this.closeTime--
        if (this.closeTime < 1) {
          this.open = false;
          window.location.reload()
          clearInterval(this.notificationTimer)
        }
    },
    /** 立即刷新按钮 */
    submitForm: function() {
      this.open = false;
      window.location.reload()
      clearInterval(this.notificationTimer)
    },
  }
}
</script>