<template>
  <div class="main-content" style="width: 50%">
    <div style="margin-bottom: 20px">
      <el-input clearable @clear="load" style="width: 400px; height: 40px" v-model="data.title" placeholder="请输入标题查询"></el-input>
      <el-button type="primary" style="height: 40px; margin-left: 10px" @click="load">搜 索</el-button>
    </div>
    <div>
      <div @click="router.push('/front/storyDetail?id=' + item.id)" v-for="item in data.tableData" :key="item.id" class="card" style="cursor: pointer; display: flex; grid-gap: 20px; margin-bottom: 10px">
        <img :src="item.img" alt="" style="display: block; width: 150px; height: 150px; border-radius: 5px">
        <div style="flex: 1">
          <div style="font-size: 20px; margin-bottom: 20px">{{ item.title }}</div>
          <div style="height: 40px; line-height: 20px; margin-bottom: 20px; color: #666" class="line2">{{ item.descr }}</div>
          <div style="font-weight: 300; display: flex; align-items: center">发布人：
            <img :src="item.userAvatar" alt="" style="display: block; width: 30px; height: 30px; border-radius: 50%">
            <span style="margin-left: 20px">发布时间：{{ item.time }}</span>
            <span style="margin-left: 20px">阅读量：{{ item.readCount }}</span>
          </div>
        </div>
      </div>
    </div>

    <div style="margin-top: 20px" v-if="data.total">
      <el-pagination @current-change="load" layout="total, prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>
  </div>
</template>

<script setup>
import { reactive } from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import router from "@/router/index.js";

const data = reactive({
  user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
  tableData: [],
  pageNum: 1,
  pageSize: 5,
  total: 0,
  title: null
})

const load = () => {
  request.get('/story/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      title: data.title,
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