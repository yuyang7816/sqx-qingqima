<template>
	<div class="video-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">订单管理</span>
			<h1 class="video-list-page__title">视频列表</h1>
			<p class="video-list-page__desc">查看订单关联的原视频与剪辑视频，支持按类型、用户、台球馆及订单编号筛选</p>
		</div>

		<div class="nf-filter-card">
			<div class="video-list-page__filter-header">筛选条件</div>
			<div class="video-list-page__filter-body">
				<div class="video-list-page__filter-item">
					<span class="video-list-page__filter-label">视频类型</span>
					<el-select
						class="video-list-page__filter-select"
						v-model="classifyT"
						placeholder="请选择视频类型"
						@change="select()"
					>
						<el-option v-for="item in homeData1" :key="item.value" :label="item.name" :value="item.id"></el-option>
					</el-select>
				</div>
				<div class="video-list-page__filter-item">
					<span class="video-list-page__filter-label">订单用户昵称</span>
					<el-input
						class="video-list-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入订单用户昵称"
						v-model="minMoney"
					></el-input>
				</div>
				<div class="video-list-page__filter-item">
					<span class="video-list-page__filter-label">手机号</span>
					<el-input
						class="video-list-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入手机号"
						v-model="maxMoney"
					></el-input>
				</div>
				<div class="video-list-page__filter-item">
					<span class="video-list-page__filter-label">台球馆名称</span>
					<el-input
						class="video-list-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入台球馆名称"
						v-model="couponName"
					></el-input>
				</div>
				<div class="video-list-page__filter-item">
					<span class="video-list-page__filter-label">桌号</span>
					<el-input
						class="video-list-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入桌号"
						v-model="goodsNameT"
					></el-input>
				</div>
				<div class="video-list-page__filter-item">
					<span class="video-list-page__filter-label">订单编号</span>
					<el-input
						class="video-list-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入订单编号"
						v-model="ordersNoT"
					></el-input>
				</div>
				<div class="video-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select">刷新</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card video-list-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
				<el-table-column prop="ordersVideoId" label="编号" width="80">
				</el-table-column>
				<el-table-column label="视频类型" width="120">
					<template slot-scope="scope">
						<span v-if="scope.row.classify==1" class="video-list-page__type--origin">原视频</span>
						<span v-if="scope.row.classify==2" class="video-list-page__type--clip">剪辑视频</span>
					</template>
				</el-table-column>
				<el-table-column prop="userName" label="订单用户昵称">
					<template slot-scope="scope">
						<span
							v-if="scope.row.userName"
							class="video-list-page__link"
							@click="updatesvideo(scope.row.userId)"
						>{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
				</el-table-column>
				<el-table-column prop="tearoomName" label="台球馆名称">
				</el-table-column>
				<el-table-column prop="goodsName" label="桌号">
				</el-table-column>
				<el-table-column prop="ordersNo" label="订单编号">
				</el-table-column>
				<el-table-column prop="videoUrl" label="视频" width="210">
					<template slot-scope="scope">
						<div>
							<video
								class="video-list-page__video"
								v-if="scope.row.videoUrl"
								:src="scope.row.videoUrl"
								type="audio/wav"
								controls="controls"
							></video>
							<span v-else>暂无视频</span>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="videoTime" label="视频时间" width="160">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
			</el-table>
			<div class="video-list-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="limit"
					:current-page="page"
					layout="total,sizes, prev, pager, next,jumper"
					:total="tableData.total"
				></el-pagination>
			</div>
		</div>

		<!-- 任务拒绝弹框 -->
		<el-dialog title="任务拒绝" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">拒绝理由：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入拒绝理由">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="refuseto()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				content: '',
				status: '',
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待审核'
					}, {
						value: 1,
						label: '审核成功'
					}, {
						value: 2,
						label: '拒绝'
					}
				],
				userName: '',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: {},
				checkBoxData: [], //多选框选择的值
				couponName: '',
				homeData1: [{
						id: '',
						name: '全部'
					},
					{
						id: 1,
						name: '原视频'
					},
					{
						id: 2,
						name: '剪辑视频'
					},
				],
				status: 0,
				maxMoney: '',
				minMoney: '',
				classifyT:'',
				times: '',
				sex: 0, //1男 2女 不限0
				sexList: [{
						value: 0,
						label: '不限'
					},
					{
						value: 1,
						label: '男'
					}, {
						value: 2,
						label: '女'
					}
				],
				goodsNameT:'',
				ordersNoT:'',
				
			}
		},
		methods: {
			// 详情跳转
			updatesvideo(userId) {
				if (userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}

			},
			
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			
			
			
			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.couponName = ''
				this.userName = ''
				this.maxMoney = ''
				this.minMoney = ''
				this.goodsNameT = ''
				this.ordersNoT = ''
				this.classifyT = ''
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('ordersVideo/selectOrdersVideoList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userName': this.minMoney,
						'tearoomName': this.couponName,
						'phone': this.maxMoney,
						'goodsName':this.goodsNameT,
						'ordersNo': this.ordersNoT,
						'classify':this.classifyT
					})
					
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			
			// 筛选信息
			animeDat2(state) {
				this.dataSelect()
			},
			
			cancelOrder(row, status) {
				let content = '确定取消此订单'

				this.$confirm(content, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activityApply/cancelActivityApply'),
						method: 'post',
						params: this.$http.adornParams({
							'activityApplyId': row.activityApplyId
						})
					}).then(({
						data
					}) => {
						if(data.code==0){
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}else{
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {
								}
							})
						}
						
					})
				})
			},
			// 删除
			deleteOrder(row){
				this.$confirm('确定删除此订单', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activityApply/deleteActivityApply'),
						method: 'post',
						params: this.$http.adornParams({
							'activityApplyId': row.activityApplyId
						})
					}).then(({
						data
					}) => {
						if(data.code==0){
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}else{
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {
								}
							})
						}
						
					})
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.video-list-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.video-list-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.video-list-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.video-list-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.video-list-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.video-list-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.video-list-page__filter-input {
	width: 200px;
}

.video-list-page__filter-select {
	width: 150px;
}

.video-list-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.video-list-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.video-list-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.video-list-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.video-list-page__link:hover {
	color: var(--nf-brand-deep, #fc0600);
}

.video-list-page__type--origin {
	color: #f56c6c;
}

.video-list-page__type--clip {
	color: var(--nf-brand, #ff3530);
}

.video-list-page__video {
	width: 180px;
	height: 100px;
}

.video-list-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.video-list-page >>> .el-table td,
.video-list-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.video-list-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.video-list-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.video-list-page >>> .el-input__inner:focus,
.video-list-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.video-list-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.video-list-page__filter-item {
		width: 100%;
	}

	.video-list-page__filter-input,
	.video-list-page__filter-select {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.video-list-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
