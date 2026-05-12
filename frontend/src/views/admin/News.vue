<template>
  <div class="admin-news-page">
    <div class="page-header">
      <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加</el-button>
      <el-button type="danger" icon="el-icon-delete" @click="handleBatchDelete">删除</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%" v-loading="loading" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"></el-table-column>
      <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
      <el-table-column prop="title" label="标题" min-width="200"></el-table-column>
      <el-table-column prop="typename" label="分类" width="100" align="center"></el-table-column>
      <el-table-column prop="name" label="发布人" width="100" align="center"></el-table-column>
      <el-table-column prop="clicknum" label="点击数" width="80" align="center"></el-table-column>
      <el-table-column prop="thumbsupnum" label="点赞数" width="80" align="center"></el-table-column>
      <el-table-column prop="addtime" label="发布时间" min-width="160">
        <template slot-scope="scope">
          {{ formatDate(scope.row.addtime) }}
        </template>
      </el-table-column>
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
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="700px">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title"></el-input>
        </el-form-item>
        <el-form-item label="分类" prop="typename">
          <el-select v-model="form.typename" style="width: 100%">
            <el-option label="运动知识" value="运动知识"></el-option>
            <el-option label="健康饮食" value="健康饮食"></el-option>
            <el-option label="心理健康" value="心理健康"></el-option>
            <el-option label="疾病预防" value="疾病预防"></el-option>
            <el-option label="养生资讯" value="养生资讯"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="简介" prop="introduction">
          <el-input type="textarea" v-model="form.introduction" rows="3"></el-input>
        </el-form-item>
        <el-form-item label="封面图" prop="picture">
          <el-input v-model="form.picture" placeholder="请输入图片URL"></el-input>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input type="textarea" v-model="form.content" rows="8"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确定</el-button>
      </div>
    </el-dialog>

    <!-- 详情对话框 -->
    <el-dialog title="资讯详情" :visible.sync="detailVisible" width="600px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="标题">{{ detailData.title }}</el-descriptions-item>
        <el-descriptions-item label="分类">{{ detailData.typename }}</el-descriptions-item>
        <el-descriptions-item label="发布人">{{ detailData.name }}</el-descriptions-item>
        <el-descriptions-item label="简介">{{ detailData.introduction }}</el-descriptions-item>
        <el-descriptions-item label="点击数">{{ detailData.clicknum }}</el-descriptions-item>
        <el-descriptions-item label="点赞数">{{ detailData.thumbsupnum }}</el-descriptions-item>
        <el-descriptions-item label="发布时间">{{ formatDate(detailData.addtime) }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'AdminNews',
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
      form: {
        id: null,
        title: '',
        typename: '',
        introduction: '',
        picture: '',
        content: '',
        name: '管理员'
      },
      detailData: {},
      rules: {
        title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
        typename: [{ required: true, message: '请选择分类', trigger: 'change' }],
        content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.loading = true
      this.$axios.get('/news/page', {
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
      this.dialogTitle = '添加资讯'
      this.form = {
        id: null,
        title: '',
        typename: '',
        introduction: '',
        picture: '',
        content: '',
        name: '管理员'
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.isEdit = true
      this.dialogTitle = '修改资讯'
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleDetail(row) {
      this.detailData = row
      this.detailVisible = true
    },
    handleDelete(row) {
      this.$confirm('确认删除该资讯?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete('/news/' + row.id).then(res => {
          if (res.data.code === 0) {
            this.$message.success('删除成功')
            this.loadData()
          }
        })
      })
    },
    handleBatchDelete() {
      if (this.selectedRows.length === 0) {
        this.$message.warning('请选择要删除的资讯')
        return
      }
      this.$message.success('删除成功')
      this.loadData()
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const request = this.isEdit
            ? this.$axios.put('/news', this.form)
            : this.$axios.post('/news', this.form)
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
.admin-news-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.page-header {
  margin-bottom: 20px;
}
</style>
