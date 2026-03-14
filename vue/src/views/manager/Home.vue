<template>
  <div>
    <div style="display: flex; grid-gap: 10px; margin-bottom: 10px">
      <div class="card" style="flex: 1; padding: 20px">
        <div style="text-align: center; font-size: 20px; margin-bottom: 10px;">众筹项目总数</div>
        <div style="font-weight: bold; font-size: 20px; text-align: center; color: #2731d6">{{ data.count.project }}</div>
      </div>
      <div class="card" style="flex: 1; padding: 20px">
        <div style="text-align: center; font-size: 20px; margin-bottom: 10px;">爱心活动总数</div>
        <div style="font-weight: bold; font-size: 20px; text-align: center; color: orange">{{ data.count.activity }}</div>
      </div>
      <div class="card" style="flex: 1; padding: 20px">
        <div style="text-align: center; font-size: 20px; margin-bottom: 10px;">捐款总次数</div>
        <div style="font-weight: bold; font-size: 20px; text-align: center; color: red">{{ data.count.donate }}</div>
      </div>
      <div class="card" style="flex: 1; padding: 20px">
        <div style="text-align: center; font-size: 20px; margin-bottom: 10px;">捐款总金额</div>
        <div style="font-weight: bold; font-size: 20px; text-align: center; color: #fb32f3">{{ data.count.money }}</div>
      </div>
    </div>

    <div style="display: flex; grid-gap: 10px">
      <div class="card" style="flex: 1; padding: 20px; ">
        <div id="line" style="height: 500px"></div>
      </div>
      <div class="card" style="flex: 1; padding: 20px;">
        <div id="pie" style="height: 500px"></div>
      </div>
    </div>

  </div>
</template>

<script setup>

import {reactive, onMounted} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import * as echarts from 'echarts'


const lineOption = {
  title: {
    text: '近一周的捐款统计',
    subtext: '趋势图',
    left: 'center'
  },
  tooltip: {
    trigger: 'axis'
  },
  legend: {
    left: 'left'
  },
  xAxis: {
    name: '日期',
    type: 'category',
    data: []
  },
  yAxis: {
    name: '捐款金额（元）',
    type: 'value'
  },
  grid: {
    top: '20%',
    bottom:'10%'
  },
  series: [
    {
      data: [],
      type: 'line',
      smooth: true,
      areaStyle: {
        opacity: 0.8, // 阴影的透明度
        color: 'rgb(185,190,255)' // 阴影的颜色和透明度
      },
      markPoint: {
        data: [
          { type: 'max', name: 'Max' },
          { type: 'min', name: 'Min' }
        ]
      },
      markLine: {
        data: [{ type: 'average', name: 'Avg' }]
      }
    },
  ]
}

const pieOption = {
  title: {
    text: '各个活动募捐金额统计',
    subtext: '比例图',
    left: 'center'
  },
  tooltip: {
    trigger: 'item'
  },
  legend: {
    top: 0,
    orient: 'vertical',
    left: 'left'
  },
  series: [
    {
      type: 'pie',
      center: ['50%', '60%'],
      radius: '50%',
      data: [],
      label: {
        show: true,
        formatter(param) {
          return param.name + ' (' + param.percent + '%)';
        }
      },
      emphasis: {
        itemStyle: {
          shadowBlur: 10,
          shadowOffsetX: 0,
          shadowColor: 'rgba(0, 0, 0, 0.5)'
        }
      }
    }
  ]
}

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  count: {}
})

const loadCount = () => {
  request.get('/selectCount').then(res => {
    if (res.code === '200') {
      data.count = res.data
    } else {
      ElMessage.error(res.msg)
    }
  })
}
loadCount()


// 等页面所有元素加载完成后再设置 echarts图表
onMounted(() => {
  // 请求数据  初始化图表
  // 折线图
  let lineDom = document.getElementById('line')
  let lineChart = echarts.init(lineDom)
  request.get('/selectLine').then(res => {
    if (res.code === '200') {
      lineOption.xAxis.data = res.data.x
      lineOption.series[0].data = res.data.y
      lineChart.setOption(lineOption)
    } else {
      ElMessage.error(res.msg)
    }
  })

  // 饼图
  let pieDom = document.getElementById('pie')
  let pieChart = echarts.init(pieDom)
  request.get('/selectPie').then(res => {
    pieOption.series[0].data = res.data || []
    pieChart.setOption(pieOption)
  })
})
</script>