<template>
  <div class="main-content">
    <div>
      <div style="margin-bottom: 20px">
        <el-input clearable @clear="load" style="width: 400px; height: 40px" v-model="data.name" placeholder="请输入名称查询" @keyup.enter="load"></el-input>
        <el-button type="primary" @click="load" style="height: 40px; margin-left: 5px">查 询</el-button>
      </div>
      <el-row :gutter="20">
        <el-col :span="8" v-for="item in data.tableData" :key="item.id" style="margin-bottom: 20px">
          <div class="card" style="padding: 0">
            <img :src="item.img" alt="" style="width: 100%; height: 320px; display: block; border-radius: 5px 5px 0 0">
            <div style="padding: 10px">
              <div style="font-size: 18px; margin-bottom: 10px">{{ item.name }}</div>
              <div style="display: flex; font-size: 16px; margin-bottom: 10px">
                <div style="flex: 1; color: red; font-weight: bold">募集金额：{{ item.total }}元</div>
                <div style="color: orange; font-weight: bold">当前募集：{{ item.current }}元</div>
              </div>
              <div style="display: flex; margin-bottom: 10px">
                <div>募集进度：</div>
                <div style="flex: 1">
                  <el-progress :duration="10" striped striped-flow :text-inside="true" :stroke-width="20" :percentage="((item.current / item.total) * 100).toFixed(2)" status="exception" />
                </div>
              </div>
              <div style="display: flex; align-items: center">
                <div style="flex: 1">{{ item.location }}</div>
                <span style="color: red; margin-right: 10px" v-if="item.donateStatus === '开启'">募捐进行中</span>
                <span style="color: #666; margin-right: 10px" v-if="item.donateStatus === '关闭'">募捐已结束</span>
                <el-button @click="router.push('/front/detail?type=众筹项目&id=' + item.id)" type="primary">捐赠爱心</el-button>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <div v-if="data.total">
      <el-pagination @current-change="load" layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

  </div>
</template>

<script setup>
import { reactive } from "vue";
import router from "@/router/index.js";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  tableData: [],
  pageNum: 1,
  pageSize: 6,
  total: 0,
  name: null
})

const load = () => {
  request.get('/project/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name,
      status: '通过'
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    } else {
      ElMessage.error(res.msg)
    }
  })
}
load()
</script>