<template>
  <div class="admin-yundongxinxi-page">
    <div class="page-header">
      <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加</el-button>
      <el-button type="danger" icon="el-icon-delete" @click="handleBatchDelete">删除</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%" v-loading="loading" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"></el-table-column>
      <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
      <el-table-column prop="yundongxiangmu" label="运动项目" min-width="120"></el-table-column>
      <el-table-column prop="yundongleixing" label="运动类型" min-width="100"></el-table-column>
      <el-table-column prop="shiherenqun" label="适合人群" min-width="120"></el-table-column>
      <el-table-column prop="xiaohaoreliang" label="消耗热量" min-width="120"></el-table-column>
      <el-table-column prop="jianyishizhang" label="建议时长" min-width="100"></el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="handleDetail(scope.row)">详情</el-button>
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
        <el-form-item label="运动项目" prop="yundongxiangmu">
          <el-input v-model="form.yundongxiangmu"></el-input>
        </el-form-item>
        <el-form-item label="运动类型" prop="yundongleixing">
          <el-select v-model="form.yundongleixing" style="width: 100%">
            <el-option v-for="item in typeList" :key="item" :label="item" :value="item"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="适合人群" prop="shiherenqun">
          <el-input v-model="form.shiherenqun"></el-input>
        </el-form-item>
        <el-form-item label="消耗热量" prop="xiaohaoreliang">
          <el-input v-model="form.xiaohaoreliang" placeholder="如: 300-500千卡/小时"></el-input>
        </el-form-item>
        <el-form-item label="建议时长" prop="jianyishizhang">
          <el-input v-model="form.jianyishizhang" placeholder="如: 30-60分钟"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </div>
    </el-dialog>

    <!-- 详情对话框 -->
    <el-dialog title="运动项目详情" :visible.sync="detailVisible" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="运动项目">{{ detailData.yundongxiangmu }}</el-descriptions-item>
        <el-descriptions-item label="运动类型">{{ detailData.yundongleixing }}</el-descriptions-item>
        <el-descriptions-item label="适合人群">{{ detailData.shiherenqun }}</el-descriptions-item>
        <el-descriptions-item label="消耗热量">{{ detailData.xiaohaoreliang }}</el-descriptions-item>
        <el-descriptions-item label="建议时长">{{ detailData.jianyishizhang }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'AdminYundongxinxi',
  data() {
    return {
      loading: false,
      tableData: [],
      pageNum: 1,
      pageSize: 10,
      total: 0,
      selectedRows: [],
      dialogVisible: false,
      detailVisible: false,
      dialogTitle: '',
      isEdit: false,
      typeList: ['跑步', '游泳', '骑行', '瑜伽', '健身', '球类运动', '攀岩', '徒步'],
      form: {
        id: null,
        yundongxiangmu: '',
        yundongleixing: '',
        shiherenqun: '',
        xiaohaoreliang: '',
        jianyishizhang: ''
      },
      detailData: {},
      rules: {
        yundongxiangmu: [{ required: true, message: '请输入运动项目', trigger: 'blur' }],
        yundongleixing: [{ required: true, message: '请选择运动类型', trigger: 'change' }]
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.loading = true
      this.$axios.get('/yundongxinxi/page', {
        params: { pageNum: this.pageNum, pageSize: this.pageSize }
      }).then(res => {
        if (res.data.code === 0) {
          this.tableData = res.data.data.records
          this.total = res.data.data.total
        }
      }).finally(() => {
        this.loading = false
      })
    },
    handleSelectionChange(val) {
      this.selectedRows = val
    },
    handleAdd() {
      this.isEdit = false
      this.dialogTitle = '添加运动项目'
      this.form = {
        id: null,
        yundongxiangmu: '',
        yundongleixing: '',
        shiherenqun: '',
        xiaohaoreliang: '',
        jianyishizhang: ''
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.isEdit = true
      this.dialogTitle = '修改运动项目'
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleDetail(row) {
      this.detailData = row
      this.detailVisible = true
    },
    handleDelete(row) {
      this.$confirm('确认删除该运动项目?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete('/yundongxinxi/' + row.id).then(res => {
          if (res.data.code === 0) {
            this.$message.success('删除成功')
            this.loadData()
          }
        })
      })
    },
    handleBatchDelete() {
      if (this.selectedRows.length === 0) {
        this.$message.warning('请选择要删除的项目')
        return
      }
      this.$message.success('删除成功')
      this.loadData()
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const request = this.isEdit
            ? this.$axios.put('/yundongxinxi', this.form)
            : this.$axios.post('/yundongxinxi', this.form)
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
    }
  }
}
</script>

<style scoped>
.admin-yundongxinxi-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.page-header {
  margin-bottom: 20px;
}
</style>
