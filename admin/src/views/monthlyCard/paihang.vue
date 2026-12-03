<template>
	<div class="paihang-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">数据统计</span>
			<h1 class="paihang-page__title">开台排行</h1>
			<p class="paihang-page__desc">按用户开台时长与订单数排行，支持昵称与时间范围筛选查询</p>
		</div>

		<div class="nf-filter-card">
			<div class="paihang-page__filter-header">筛选条件</div>
			<div class="paihang-page__filter-body">
				<div class="paihang-page__filter-item">
					<span class="paihang-page__filter-label">用户昵称</span>
					<el-input
						class="paihang-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入用户昵称"
						v-model="title"
					></el-input>
				</div>
				<div class="paihang-page__filter-item">
					<span class="paihang-page__filter-label">开始时间</span>
					<el-date-picker
						class="paihang-page__filter-date"
						v-model="startTime"
						align="right"
						type="datetime"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
					></el-date-picker>
				</div>
				<div class="paihang-page__filter-item">
					<span class="paihang-page__filter-label">截止时间</span>
					<el-date-picker
						class="paihang-page__filter-date"
						v-model="endTime"
						align="right"
						type="datetime"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择截止时间"
					></el-date-picker>
				</div>
				<div class="paihang-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card paihang-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
				<el-table-column prop="userId" label="编号" width="80">
					<template slot-scope="scope">
						{{ scope.$index + 1 }}
					</template>
				</el-table-column>
				<el-table-column prop="userName" label="用户昵称">
					<template slot-scope="scope">
						<span
							class="paihang-page__link"
							@click="updates(scope.row.userId)"
						>{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column label="图像">
					<template slot-scope="scope">
						<img v-if="scope.row.avatar == null" src="~@/assets/img/avatar.png" alt="" width="40" height="40">
						<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
					</template>
				</el-table-column>
				<el-table-column prop="ordersCount" label="订单总数">
				</el-table-column>
				<el-table-column prop="durationHms" label="开台总时长">
				</el-table-column>
			</el-table>
			<div class="paihang-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="size"
					:current-page="page"
					layout="total,sizes, prev, pager, next"
					:total="tableData.total"
				></el-pagination>
			</div>
		</div>

		<!-- 回复 -->
		<el-dialog title="回复" :visible.sync="dialogFormVisible" center>
			<el-form :model="form">
				<el-form-item label="回复内容：" :label-width="formLabelWidth">
					<el-input v-model="form.reply" type="textarea" :rows="4" style="width:65%;" placeholder="请输入回复内容">
					</el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="replyNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				goodsId: '',
				form: {
					commentId: '',
					reply: ''
				},
				scoreType: 0,
				scoreTypes: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '好评'
					},
					{
						value: 2,
						label: '中评'
					},
					{
						value: 3,
						label: '差评'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
				content: '',
				title: '',
				userName: '',
				phone: '',
				startTime: '',
				endTime: '',
				tearoomName:'',
				city:'',

			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 刷新
			refresh() {
				this.dataSelect()
			},
			//搜索
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.title = ''
				this.userName = ''
				this.endTime = ''
				this.startTime = ''
				this.tearoomName = ''
				this.city = ''
				this.page = 1
				this.dataSelect()
			},
			// 回复
			replyClick(row) {
				this.dialogFormVisible = true
				this.form.commentId = row.commentId
				this.form.reply = row.reply
			},
			replyNoticeTo() {
				this.$http({
					url: this.$http.adornUrl('selfGoodsComment/reply'),
					method: 'get',
					params: this.$http.adornParams({
						'commentId': this.form.commentId,
						'reply': this.form.reply,
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '回复成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
					this.dialogFormVisible = false
				})
			},
			// 删除评论
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`selfGoodsComment/delete?id=${row.commentId}`),
						method: 'get',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						if (data.status == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}
					})
				}).catch(() => {})
			},
			// 获取地址数据
			dataSelect() {
				let goodsId = this.$route.query.goodsId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/selectUserByOrdersHourList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userName': this.title,
						'phone':'',
						'city':this.city,
						'startTime':this.startTime,
						'endTime':this.endTime,
						'tearoomName':this.tearoomName,

					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if(data.data.records.length>0){
						for(var i in data.data.records){
							if(data.data.records[i].duration){
								const seconds = Number(data.data.records[i].duration)
								const hours = Math.floor(seconds / 3600); // 10 / 3600 约等于 0.0027，Math.floor 取整后为 0
								    // 计算剩余的秒数
								    seconds = seconds % 3600; // 10 % 3600 结果为 10
								    // 计算分钟数
								    const minutes = Math.floor(seconds / 60); // 10 / 60 约等于 0.167，Math.floor 取整后为 0
								    // 计算最终剩余的秒数
								    seconds = seconds % 60; // 10 % 60 结果为 10
								    // 将结果格式化为字符串，确保每个部分都是两位数
								    const formattedHours = String(hours).padStart(2, '0'); // 结果为 "00"
								    const formattedMinutes = String(minutes).padStart(2, '0'); // 结果为 "00"
								    const formattedSeconds = String(seconds).padStart(2, '0'); // 结果为 "10"
								
								data.data.records[i].durationHms = formattedHours+'时'+formattedMinutes+'分'+formattedSeconds+'秒'
								
							}
						}
						
					}
					
					
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 详情跳转
			updates(userId) {
				if(userId){
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}
				
			},
		},
		activated() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.paihang-page {
	overflow-x: hidden;
}

.paihang-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.paihang-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.paihang-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.paihang-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.paihang-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.paihang-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.paihang-page__filter-input {
	width: 200px;
}

.paihang-page__filter-date {
	width: 200px;
}

.paihang-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.paihang-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.paihang-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.paihang-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.paihang-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.paihang-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.paihang-page >>> .el-table td,
.paihang-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.paihang-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.paihang-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.paihang-page >>> .el-input__inner:focus,
.paihang-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.paihang-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.paihang-page__filter-item {
		width: 100%;
	}

	.paihang-page__filter-input,
	.paihang-page__filter-date {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.paihang-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
