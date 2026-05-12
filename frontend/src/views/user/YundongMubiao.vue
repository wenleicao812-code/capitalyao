<template>
  <div class="yundongmubiao-page">
    <div class="page-header">
      <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加运动目标</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%" v-loading="loading">
      <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
      <el-table-column prop="yundongmingcheng" label="运动名称" min-width="120"></el-table-column>
      <el-table-column prop="yundongleixing" label="运动类型" min-width="120"></el-table-column>
      <el-table-column prop="mubiao" label="目标" min-width="200"></el-table-column>
      <el-table-column prop="kaishishijian" label="开始时间" min-width="160">
        <template slot-scope="scope">
          {{ formatDate(scope.row.kaishishijian) }}
        </template>
      </el-table-column>
      <el-table-column prop="jieshushijian" label="结束时间" min-width="160">
        <template slot-scope="scope">
          {{ formatDate(scope.row.jieshushijian) }}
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

    <!-- 添加/编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="运动名称" prop="yundongmingcheng">
          <el-input v-model="form.yundongmingcheng"></el-input>
        </el-form-item>
        <el-form-item label="运动类型" prop="yundongleixing">
          <el-select v-model="form.yundongleixing" style="width: 100%">
            <el-option v-for="item in typeList" :key="item" :label="item" :value="item"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="目标" prop="mubiao">
          <el-input type="textarea" v-model="form.mubiao" rows="3"></el-input>
        </el-form-item>
        <el-form-item label="开始时间" prop="kaishishijian">
          <el-date-picker v-model="form.kaishishijian" type="datetime" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="结束时间" prop="jieshushijian">
          <el-date-picker v-model="form.jieshushijian" type="datetime" style="width: 100%"></el-date-picker>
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
export default {
  name: 'YundongMubiao',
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
      typeList: ['跑步', '游泳', '骑行', '瑜伽', '健身', '球类运动', '攀岩', '徒步'],
      form: {
        id: null,
        yundongmingcheng: '',
        yundongleixing: '',
        mubiao: '',
        kaishishijian: '',
        jieshushijian: ''
      },
      rules: {
        yundongmingcheng: [{ required: true, message: '请输入运动名称', trigger: 'blur' }],
        yundongleixing: [{ required: true, message: '请选择运动类型', trigger: 'change' }],
        mubiao: [{ required: true, message: '请输入目标', trigger: 'blur' }],
        kaishishijian: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
        jieshushijian: [{ required: true, message: '请选择结束时间', trigger: 'change' }]
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.loading = true
      const userInfo = JSON.parse(localStorage.getItem('userInfo') || '{}')
      this.$axios.get('/yundongmubiao/page', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          yonghuzhanghao: userInfo.yonghuzhanghao
        }
      }).then(res => {
        if (res.data.code === 0) {
          this.tableData = res.data.data.records
          this.total = res.data.data.total
        }
      }).finally(() => {
        this.loading = false
      })
    },
    handleAdd() {
      this.isEdit = false
      this.dialogTitle = '添加运动目标'
      this.form = {
        id: null,
        yundongmingcheng: '',
        yundongleixing: '',
        mubiao: '',
        kaishishijian: '',
        jieshushijian: ''
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.isEdit = true
      this.dialogTitle = '修改运动目标'
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleDelete(row) {
      this.$confirm('确认删除该运动目标?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete('/yundongmubiao/' + row.id).then(res => {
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
            yonghuxingming: userInfo.yonghuxingming
          }
          const request = this.isEdit
            ? this.$axios.put('/yundongmubiao', data)
            : this.$axios.post('/yundongmubiao', data)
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
      return new Date(date).toLocaleString('zh-CN')
    }
  }
}
</script>

<style scoped>
.yundongmubiao-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.page-header {
  margin-bottom: 20px;
}
</style>
