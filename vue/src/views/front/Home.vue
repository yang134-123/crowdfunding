<template>
  <div class="main-content">
    <el-carousel height="400px" style="margin-bottom: 40px">
      <el-carousel-item v-for="item in data.carouselList" :key="item.id" style="border-radius: 10px; overflow: hidden">
        <img @click="router.push('/front/activityDetail?id=' + item.id)" :src="item.img" alt="" style="width: 100%; cursor: pointer">
      </el-carousel-item>
    </el-carousel>

    <div style="margin-bottom: 40px">
      <div style="font-size: 24px; margin-bottom: 5px">紧急众筹项目</div>
      <div style="font-weight: 300">让我们携手一起创造生命的传奇</div>
      <div style="text-align: right; margin-bottom: 10px"><span @click="router.push('/front/project')" style="color: #2271e6; cursor: pointer">查看更多</span></div>
      <div>
        <el-row :gutter="20">
          <el-col :span="8" v-for="item in data.projectList" :key="item.id">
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
                    <el-progress :text-inside="true" :stroke-width="20" :percentage="((item.current / item.total) * 100).toFixed(2)" status="exception" />
                  </div>
                </div>
                <div style="text-align: right">
                  <el-button @click="router.push('/front/detail?type=众筹项目&id=' + item.id)" type="primary">捐赠爱心</el-button>
                </div>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>

    <div style="margin-bottom: 40px">
      <div style="font-size: 24px; margin-bottom: 5px">爱心公益</div>
      <div style="font-weight: 300">我为人人，人人为我</div>
      <div style="text-align: right; margin-bottom: 10px"><span @click="router.push('/front/activity')" style="color: #2271e6; cursor: pointer">查看更多</span></div>
      <div>
        <el-row :gutter="20">
          <el-col :span="8" v-for="item in data.activityList" :key="item.id">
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
                    <el-progress :text-inside="true" :stroke-width="20" :percentage="((item.current / item.total) * 100).toFixed(2)" status="exception" />
                  </div>
                </div>
                <div style="text-align: right">
                  <el-button @click="router.push('/front/detail?type=公益活动&id=' + item.id)" type="primary">捐赠爱心</el-button>
                </div>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>

    <div style="margin-bottom: 40px">
      <div style="font-size: 24px; margin-bottom: 5px">爱心事迹</div>
      <div style="font-weight: 300">接受爱，传递爱，分享爱</div>
      <div style="text-align: right; margin-bottom: 10px"><span @click="router.push('/front/story')" style="color: #2271e6; cursor: pointer">查看更多</span></div>

      <div>
        <el-row :gutter="10">
         <el-col :span="12"  v-for="item in data.storyList" :key="item.id">
           <div @click="router.push('/front/storyDetail?id=' + item.id)" class="card" style="cursor: pointer; display: flex; grid-gap: 20px; margin-bottom: 10px">
             <img :src="item.img" alt="" style="display: block; width: 120px; height: 120px; border-radius: 5px">
             <div style="flex: 1">
               <div style="font-size: 20px; margin-bottom: 10px">{{ item.title }}</div>
               <div style="height: 40px; line-height: 20px; margin-bottom: 10px; color: #666" class="line2">{{ item.descr }}</div>
               <div style="font-weight: 300; display: flex; align-items: center">发布人：
                 <img :src="item.userAvatar" alt="" style="display: block; width: 30px; height: 30px; border-radius: 50%">
                 <span style="margin-left: 20px">发布时间：{{ item.time }}</span>
                 <span style="margin-left: 20px">阅读量：{{ item.readCount }}</span>
               </div>
             </div>
           </div>
         </el-col>
        </el-row>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive} from "vue";
import request from "@/utils/request.js";
import router from "@/router/index.js";

const data = reactive({
  carouselList: [],
  activityList: [],
  projectList: [],
  storyList: []
})

request.get('/carousel/selectAll').then(res => {
  data.carouselList = res.data
})

request.get('/activity/selectAll', {
  params: {
    donateStatus: '开启'
  }
}).then(res => {
  data.activityList = res.data.splice(0, 3)
})

request.get('/project/selectAll', {
  params: {
    status: '通过',
    donateStatus: '开启'
  }
}).then(res => {
  data.projectList = res.data.splice(0, 3)
})

request.get('/story/selectAll', {
  params: {
    status: '通过'
  }
}).then(res => {
  data.storyList = res.data.splice(0, 4)
})
</script>