<template>
  <div class="shentishuju-page">
    <div class="page-header">
      <el-button type="primary" icon="el-icon-plus" @click="handleAdd">记录身体数据</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%" v-loading="loading">
      <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
      <el-table-column prop="shengao" label="身高(m)" width="100" align="center"></el-table-column>
      <el-table-column prop="tizhong" label="体重(kg)" width="100" align="center"></el-table-column>
      <el-table-column prop="xueya" label="血压" width="100" align="center"></el-table-column>
      <el-table-column prop="xinlv" label="心率" width="80" align="center"></el-table-column>
      <el-table-column prop="xuetang" label="血糖" width="80" align="center"></el-table-column>
      <el-table-column prop="xueyang" label="血氧" width="80" align="center"></el-table-column>
      <el-table-column prop="celiangriqi" label="测量日期" min-width="160">
        <template slot-scope="scope">
          {{ formatDate(scope.row.celiangriqi) }}
        </template>
      </el-table-column>
      <el-table-column label="BMI" width="100" align="center">
        <template slot-scope="scope">
          {{ calculateBMI(scope.row.shengao, scope.row.tizhong) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180" fixed="right">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="handleEdit(scope.row)">修改</el-button>
          <el-button type="text" size="small" style="color: #f56c6c" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      @current-change="handlePageChange"
      :current-page="pageNum"
      :page-size="pageSize"
      :total="total"
      layout="total, prev, pager, next"
      style="margin-top: 20px; text-align: right;">
    </el-pagination>

    <!-- 图表 -->
    <div class="chart-section" v-if="tableData.length > 0">
      <h3>身体数据趋势</h3>
      <div ref="trendChart" class="trend-chart"></div>
    </div>

    <!-- 添加/编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <div class="form-row">
          <el-form-item label="身高(m)" prop="shengao">
            <el-input v-model="form.shengao" placeholder="如: 1.75"></el-input>
          </el-form-item>
          <el-form-item label="体重(kg)" prop="tizhong">
            <el-input v-model="form.tizhong" placeholder="如: 70"></el-input>
          </el-form-item>
        </div>
        <div class="form-row">
          <el-form-item label="血压" prop="xueya">
            <el-input v-model="form.xueya" placeholder="如: 120/80"></el-input>
          </el-form-item>
          <el-form-item label="心率" prop="xinlv">
            <el-input v-model.number="form.xinlv" placeholder="如: 72"></el-input>
          </el-form-item>
        </div>
        <div class="form-row">
          <el-form-item label="血糖" prop="xuetang">
            <el-input v-model="form.xuetang" placeholder="如: 5.5"></el-input>
          </el-form-item>
          <el-form-item label="血氧" prop="xueyang">
            <el-input v-model.number="form.xueyang" placeholder="如: 98"></el-input>
          </el-form-item>
        </div>
        <el-form-item label="测量日期" prop="celiangriqi">
          <el-date-picker v-model="form.celiangriqi" type="datetime" style="width: 100%"></el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'ShentiShuju',
  data() {
    return {
      loading: false,
      tableData: [],
      pageNum: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      isEdit: false,
      form: {
        id: null,
        shengao: '',
        tizhong: '',
        xueya: '',
        xinlv: null,
        xuetang: '',
        xueyang: null,
        celiangriqi: ''
      },
      rules: {
        shengao: [{ required: true, message: '请输入身高', trigger: 'blur' }],
        tizhong: [{ required: true, message: '请输入体重', trigger: 'blur' }],
        celiangriqi: [{ required: true, message: '请选择测量日期', trigger: 'change' }]
      },
      trendChart: null
    }
  },
  mounted() {
    this.loadData()
  },
  beforeDestroy() {
    if (this.trendChart) this.trendChart.dispose()
  },
  methods: {
    loadData() {
      this.loading = true
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      this.$axios.get('/shentishuju/page', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          yonghuzhanghao: userInfo.yonghuzhanghao
        }
      }).then(res => {
        if (res.data.code === 0) {
          this.tableData = res.data.data.records
          this.total = res.data.data.total
          this.$nextTick(() => {
            if (this.tableData.length > 0) {
              this.initChart()
            }
          })
        }
      }).finally(() => {
        this.loading = false
      })
    },
    calculateBMI(shengao, tizhong) {
      if (!shengao || !tizhong) return '-'
      const bmi = (parseFloat(tizhong) / (parseFloat(shengao) * parseFloat(shengao))).toFixed(1)
      return bmi
    },
    initChart() {
      if (this.trendChart) this.trendChart.dispose()
      this.trendChart = echarts.init(this.$refs.trendChart)
      
      const dates = this.tableData.map(item => this.formatDate(item.celiangriqi)).reverse()
      const weights = this.tableData.map(item => item.tizhong).reverse()
      
      this.trendChart.setOption({
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: dates },
        yAxis: { type: 'value', name: '体重(kg)' },
        series: [{
          data: weights,
          type: 'line',
          smooth: true,
          areaStyle: {
            color: {
              type: 'linear',
              x: 0, y: 0, x2: 0, y2: 1,
              colorStops: [
                { offset: 0, color: 'rgba(103, 194, 58, 0.3)' },
                { offset: 1, color: 'rgba(103, 194, 58, 0.05)' }
              ]
            }
          },
          lineStyle: { color: '#67C23A', width: 3 },
          itemStyle: { color: '#67C23A' }
        }]
      })
    },
    handleAdd() {
      this.isEdit = false
      this.dialogTitle = '记录身体数据'
      this.form = {
        id: null,
        shengao: '',
        tizhong: '',
        xueya: '',
        xinlv: null,
        xuetang: '',
        xueyang: null,
        celiangriqi: new Date()
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.isEdit = true
      this.dialogTitle = '修改身体数据'
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleDelete(row) {
      this.$confirm('确认删除该身体数据?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete('/shentishuju/' + row.id).then(res => {
          if (res.data.code === 0) {
            this.$message.success('删除成功')
            this.loadData()
          }
        })
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
          const data = {
            ...this.form,
            yonghuzhanghao: userInfo.yonghuzhanghao,
            yonghuxingming: userInfo.yonghuxingming,
            xingbie: userInfo.xingbie,
            nianling: userInfo.nianling
          }
          const request = this.isEdit
            ? this.$axios.put('/shentishuju', data)
            : this.$axios.post('/shentishuju', data)
          request.then(res => {
            if (res.data.code === 0) {
              this.$message.success(this.isEdit ? '修改成功' : '添加成功')
              this.dialogVisible = false
              this.loadData()
            }
          })
        }
      })
    },
    handlePageChange(page) {
      this.pageNum = page
      this.loadData()
    },
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleDateString('zh-CN')
    }
  }
}
</script>

<style scoped>
.shentishuju-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.page-header {
  margin-bottom: 20px;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.chart-section {
  margin-top: 30px;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 8px;
}

.chart-section h3 {
  margin-bottom: 15px;
  color: #333;
}

.trend-chart {
  width: 100%;
  height: 300px;
}
</style>
