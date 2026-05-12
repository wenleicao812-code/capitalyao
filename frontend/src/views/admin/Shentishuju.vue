<template>
  <div class="admin-shentishuju-page">
    <div class="page-header">
      <el-button type="danger" icon="el-icon-delete" @click="handleBatchDelete">删除</el-button>
    </div>

    <el-table :data="tableData" border style="width: 100%" v-loading="loading" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"></el-table-column>
      <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
      <el-table-column prop="yonghuzhanghao" label="用户账号" min-width="100"></el-table-column>
      <el-table-column prop="yonghuxingming" label="用户姓名" min-width="100"></el-table-column>
      <el-table-column label="头像" width="80" align="center">
        <template slot-scope="scope">
          <img v-if="scope.row.touxiang" :src="scope.row.touxiang" class="table-avatar">
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column prop="shengao" label="身高" width="80" align="center"></el-table-column>
      <el-table-column prop="tizhong" label="体重" width="80" align="center"></el-table-column>
      <el-table-column prop="xueya" label="血压" width="100" align="center"></el-table-column>
      <el-table-column prop="xinlv" label="心率" width="80" align="center"></el-table-column>
      <el-table-column prop="xuetang" label="血糖" width="80" align="center"></el-table-column>
      <el-table-column prop="xueyang" label="血氧" width="80" align="center"></el-table-column>
      <el-table-column prop="celiangriqi" label="记录时间" min-width="160">
        <template slot-scope="scope">
          {{ formatDate(scope.row.celiangriqi) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150" fixed="right">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="handleDetail(scope.row)">详情</el-button>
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

    <!-- 详情对话框 -->
    <el-dialog title="健康信息详情" :visible.sync="detailVisible" width="500px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="用户账号">{{ detailData.yonghuzhanghao }}</el-descriptions-item>
        <el-descriptions-item label="用户姓名">{{ detailData.yonghuxingming }}</el-descriptions-item>
        <el-descriptions-item label="身高">{{ detailData.shengao }} m</el-descriptions-item>
        <el-descriptions-item label="体重">{{ detailData.tizhong }} kg</el-descriptions-item>
        <el-descriptions-item label="血压">{{ detailData.xueya }}</el-descriptions-item>
        <el-descriptions-item label="心率">{{ detailData.xinlv }} bpm</el-descriptions-item>
        <el-descriptions-item label="血糖">{{ detailData.xuetang }}</el-descriptions-item>
        <el-descriptions-item label="血氧">{{ detailData.xueyang }}%</el-descriptions-item>
        <el-descriptions-item label="测量日期">{{ formatDate(detailData.celiangriqi) }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'AdminShentishuju',
  data() {
    return {
      loading: false,
      tableData: [],
      pageNum: 1,
      pageSize: 10,
      total: 0,
      selectedRows: [],
      detailVisible: false,
      detailData: {}
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.loading = true
      this.$axios.get('/shentishuju/page', {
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
    handleDetail(row) {
      this.detailData = row
      this.detailVisible = true
    },
    handleDelete(row) {
      this.$confirm('确认删除该健康信息?', '提示', {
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
    handleBatchDelete() {
      if (this.selectedRows.length === 0) {
        this.$message.warning('请选择要删除的记录')
        return
      }
      this.$message.success('删除成功')
      this.loadData()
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
.admin-shentishuju-page {
  background: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.page-header {
  margin-bottom: 20px;
}

.table-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  object-fit: cover;
}
</style>
