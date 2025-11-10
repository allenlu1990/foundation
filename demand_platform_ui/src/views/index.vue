<template>
  <div :style="'height:' + screenHeight">
    <el-container :style="'height:' + topContainerHeight">
      <el-main style="padding: 0">
        <el-row :style="'height:' + topHeight">
          <el-col :span="12" :style="'height:' + topHeight">
            <el-card class="myCard topAttr">
              <i class="el-icon-user-solid"></i>
              <span style="font-size: 20px; color: #FFFFFF;">用户名：{{nickName}}</span>
            </el-card>
          </el-col>
          <el-col :span="12" :style="'height:' + topHeight">
            <el-card class="myCard topAttr">
              <span style="font-size: 20px; color: #FFFFFF;">用户在线数：{{loginNum}}人</span>
            </el-card>
          </el-col>
        </el-row>
      </el-main>
    </el-container>
    <el-container :style="'height:' + bottomContainerHeight">
      <el-main width="60%">
        <el-card style="margin-left: 10px;" :style="'height:' + carouselHeight">
          <!-- <el-carousel :height="Number.parseFloat(carouselHeight) - 30 + 'px'">
            <el-carousel-item >
              <img src="@/assets/image/login-background2.jpg" class="carouselImg" />
            </el-carousel-item>
            <el-carousel-item >
              <img src="@/assets/image/profile.jpg" class="carouselImg" />
            </el-carousel-item>
          </el-carousel> -->
        </el-card>

        <el-card class="modelStyle" align="left" :style="'height:' + bottomHeight">
          <h3 style="margin-top: 10px;">联系我们【智能制造推进部】</h3>
          <span>邮箱：dingling@scc.com.cn;xiongjb@scc.com.cn;luzf@scc.com.cn</span>
          <br/>
          <br/>
          <span>电话：5143;5851</span>
        </el-card>
      </el-main>
      <el-aside width="35%">
        <el-card class="modelStyle" :style="'height:' + heatMapHeight" style="width:95%;">
          <!-- <div :style="'height:' + heatMapHeight" ref="heatMapOption"></div> -->
        </el-card>
        <el-card class="modelStyle" style="width:95%" :style="'height:' + gitCardHeight" >
          <el-scrollbar :style="'height:' + gitCardHeight" >
	                <el-calendar class="calendar" v-model="value" ></el-calendar> 
          </el-scrollbar>
        </el-card>
      </el-aside>
    </el-container>
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body :close-on-click-modal="false" :show-close="false" :close-on-press-escape="false">
      <reset-pwd v-if="open" v-on:closePwdDialog="closePwdDialog"></reset-pwd>
    </el-dialog>
  </div>
</template>

<script>
import { list } from "@/api/monitor/online";
import { countLoginNumberByDate } from "@/api/monitor/logininfor";
import { getFormatDate } from "@/utils/dateUtil";
import resetPwd from './system/user/profile/resetPwd.vue';
import echarts from "echarts";
require("echarts/dist/extension/dataTool.js");

export default {
  components: { resetPwd },
  data() {
    return {
      value: new Date(),
      activeName: "first",
      // 屏幕高度
      screenHeight: '',
      // 上边容器的高度
      topContainerHeight: '',
      // 用户/登陆人数col高度
      topHeight: "80px",
      // 下边容器的高度
      bottomContainerHeight: '',
      // 走马灯图col高度
      carouselHeight: '',
      // 联系方式col高度
      bottomHeight: "140px",
      // 热力图col高度
      heatMapHeight: '250px',
      // git记录显示框高度
      gitCardHeight: '',
      // 用户姓名
      nickName: localStorage.getItem("nickName"),
      // 登录用户
      loginNum: 0,
      // git提交记录列表
      commitItemList: [],
      // 定时器
      timer: null,
      open: false,
      title: undefined,
    };
  },
  created() {
    this.setHeight();
    this.getLoginNum();
    if (localStorage.getItem("isLegalOfPassword") === "2") {
      this.open = true;
      this.title = "强化当前密码"
    }
  },
  beforeDestroy() {
    clearInterval(this.timer);
    this.timer = null;
  },
  mounted() {
    // 窗⼝⼤⼩发⽣改变时,调⽤⼀次
    window.onresize = () =>{
      // this.screenWidth =  window.innerWidth;
      this.clearOption();
      this.setHeight();
      if (this.$refs.heatMapOption) {
        this.initHeatMapOption();
      }
    }
    this.initHeatMapOption();

    clearTimeout(this.timer); //清除延迟执行
    this.timer = setTimeout(() => {
      //设置延迟执行
      this.getLoginNum();
    }, 170);
    this.timer = setInterval(() => {
      this.getLoginNum();
    }, 120000);
  },
  methods: {
    handleClick(tab, event) {
      console.log(tab, event);
    },
    setHeight() {
      let headerSpaceHeight = 90;
      this.screenHeight = (document.documentElement.clientHeight - headerSpaceHeight) + "px";
      this.topContainerHeight = Number.parseInt(this.topHeight) + 20 + 'px';
      this.bottomContainerHeight = Number.parseInt(this.screenHeight) - Number.parseInt(this.topContainerHeight) + 'px';
      let leaveHeight = Number.parseInt(this.bottomContainerHeight) - Number.parseInt(this.bottomHeight) - 60;
      this.carouselHeight = leaveHeight * 1.0 + "px";
      this.gitCardHeight = Number.parseInt(this.bottomContainerHeight) - Number.parseInt(this.heatMapHeight) - 60 + "px";
    },
    getLoginNum() {
      list().then((response) => {
        this.loginNum = response.total;
      });
    },
    clearOption() {
      if (this.$refs.heatMapOption) {
        let heatMap = echarts.init(this.$refs.heatMapOption);
        heatMap.dispose();
      }
    },
    initHeatMapOption() {
      let heatMapOption = this.getHeatMapOption();
      heatMapOption.title.text = "最近30天登录人次热力图";
      let beginDate = getFormatDate(new Date().getTime() - 29 * 24 * 3600 * 1000, "yyyy-MM-dd");
      let endDate = getFormatDate(new Date().getTime(), "yyyy-MM-dd");
      heatMapOption.calendar.range = [beginDate, endDate];
      countLoginNumberByDate({beginTime: beginDate, endTime: endDate}).then((response) => {
        let data = [];
        if (response.data != null && response.data.length > 0) {
          for (let obj of response.data) {
            data.push([obj.dateString, obj.num]);
          }
        }
        heatMapOption.series.data = data;
        let heatMap = echarts.init(this.$refs.heatMapOption);
        heatMap.clear();
        heatMap.setOption(heatMapOption);
      });
      
    },

    getHeatMapOption() {
      let heatMapOption = {
        title: {
          top: 10,
          left: 'center',
          text: undefined
        },
        tooltip: {
          position: 'top',
          formatter: function (p) {
            var format = echarts.format.formatTime('yyyy-MM-dd', p.data[0]);
            return format + ': ' + p.data[1];
          }
        },
        visualMap: {
          min: 0,
          max: 250,
          type: 'piecewise',
          orient: 'horizontal',
          left: 'center',
          top: 45,
          inRange: {
                //红蓝相间
                color:['#5A8BC7', '#7E9FB9', '#A3B5A9', '#C9CB9D', '#ECE191', '#FEDC88', '#FCC080', '#FBA279', '#F98673', '#F7676C']
                }
                
        },
        
        calendar: {
          top: 90,
          left: 30,
          right: 30,
          cellSize: ['auto', 15],
          range: undefined,
          itemStyle: {
            borderWidth: 0.5
          },
          yearLabel: { show: false }
          
        },
        series: {
          type: 'heatmap',
          coordinateSystem: 'calendar',
          data: [],
       
        }
      };
      return heatMapOption;
    },
    closePwdDialog() {
      this.open = false;
    },
  },
};
</script>


<style scoped>
.el-header,
.el-footer {
  background-color: rgba(255, 255, 255, 0.904);
  color: #333;
  text-align: left;
  /* line-height: 60px; */
}

.el-aside {
  background-color: rgb(255, 255, 255, 0.904);
  color: #333;
  /* padding: 10; */
  /* text-align: left; */
  /* line-height: 30px; */
  /* margin-bottom: 40px; */
}

.el-main {
  background-color: rgb(255, 255, 255, 0.904);
  color: #333;
  text-align: center;
  /* line-height: 100px; */
  padding: 10;
}

 .calendar /deep/.el-calendar-table .el-calendar-day{
    width: 65px;
    height: 45px;
  }

  
body > .el-container {
  margin-bottom: 40px;
}

.el-container:nth-child(5) .el-aside,
.el-container:nth-child(6) .el-aside {
  line-height: 260px;
}

.el-container:nth-child(7) .el-aside {
  line-height: 320px;
}

.iframe_show {
  width: 100%;
  height: 670px;
}

.link_button {
  border: none;
  color: white;
  padding: 15px 32px;
  text-align: middle;
  text-decoration: none;
  display: inline-block;
  font-size: 14px;
}

.myCard {
  /* background-color: transparent !important; */
  /* background-color: rgba(187, 206, 118, 0.822); */
  height: 100%;
  /* text-align: center; */
}
.topAttr {
  line-height: 50px;
  background: #238ff9;
  text-align:right
}
.modelStyle {
  margin-top: 10px;
  margin-left: 10px;
}
.carouselImg {
  height: 100%; 
  width: 100%; 
  display: inline-block;
}
</style>