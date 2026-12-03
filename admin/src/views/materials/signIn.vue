<template>
	<div class="sign-in-list-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">内容管理</span>
			<h1 class="sign-in-list-page__title">文章管理</h1>
			<p class="sign-in-list-page__desc">查看与管理文章内容，支持按分类、标题、内容、状态与时间筛选</p>
		</div>

		<div class="nf-filter-card">
			<div class="sign-in-list-page__filter-header">筛选条件</div>
			<div class="sign-in-list-page__filter-body">
				<div class="sign-in-list-page__filter-item">
					<span class="sign-in-list-page__filter-label">内容分类</span>
					<el-select
						class="sign-in-list-page__filter-select"
						v-model="classifyIdT"
						placeholder="请内容分类"
						@change="selectW()"
					>
						<el-option
							v-for="(item, index) in classifyIds"
							:key="index"
							:label="item.name"
							:value="item.id"
						></el-option>
					</el-select>
				</div>
				<div class="sign-in-list-page__filter-item">
					<span class="sign-in-list-page__filter-label">分类</span>
					<el-select
						class="sign-in-list-page__filter-select"
						v-model="parentId"
						:disabled="classifyIdT == ''"
						placeholder="请内容分类"
						@change="select()"
					>
						<el-option
							v-for="(item, index) in classifyIdEr"
							:key="index"
							:label="item.title"
							:value="item.wordId"
						></el-option>
					</el-select>
				</div>
				<div class="sign-in-list-page__filter-item">
					<span class="sign-in-list-page__filter-label">标题</span>
					<el-input
						class="sign-in-list-page__filter-input"
						@keydown.enter.native="select"
						placeholder="请输入标题"
						v-model="minMoney"
						clearable
					></el-input>
				</div>
				<div class="sign-in-list-page__filter-item">
					<span class="sign-in-list-page__filter-label">内容</span>
					<el-input
						class="sign-in-list-page__filter-input"
						@keydown.enter.native="select"
						placeholder="请输入内容"
						v-model="maxMoney"
						clearable
					></el-input>
				</div>
				<div class="sign-in-list-page__filter-item">
					<span class="sign-in-list-page__filter-label">状态</span>
					<el-select
						class="sign-in-list-page__filter-select"
						v-model="statusT"
						placeholder="请选择状态"
						@change="select()"
					>
						<el-option
							v-for="item in states1"
							:key="item.value"
							:label="item.label"
							:value="item.value"
						></el-option>
					</el-select>
				</div>
				<div class="sign-in-list-page__filter-item">
					<span class="sign-in-list-page__filter-label">开始时间</span>
					<el-date-picker
						class="sign-in-list-page__filter-date"
						v-model="startTime"
						align="right"
						type="datetime"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
					></el-date-picker>
				</div>
				<div class="sign-in-list-page__filter-item">
					<span class="sign-in-list-page__filter-label">截止时间</span>
					<el-date-picker
						class="sign-in-list-page__filter-date"
						v-model="endTime"
						align="right"
						type="datetime"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择截止时间"
					></el-date-picker>
				</div>
				<div class="sign-in-list-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="select">刷新</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card sign-in-list-page__table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
				<el-table-column prop="wordId" label="编号" width="80" fixed="left"></el-table-column>
				<el-table-column prop="banner.name" label="内容分类" width="100"></el-table-column>
				<el-table-column prop="parent.title" label="分类" width="100"></el-table-column>
				<el-table-column prop="title" label="标题" fixed="left">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover" v-if="scope.row.title">
							<div
								class="sign-in-list-page__cell-clamp"
								slot="reference"
							>{{ scope.row.title }}</div>
							<div class="sign-in-list-page__popover-content">{{ scope.row.title }}</div>
						</el-popover>
						<div v-else> - </div>
					</template>
				</el-table-column>
				<el-table-column prop="titleImg" label="图片" width="200">
					<template slot-scope="scope">
						<div v-if="scope.row.titleImg">
							<div
								v-for="(item, index) in scope.row.titleImg.split(',')"
								:key="index"
								class="sign-in-list-page__img-wrap"
							>
								<el-popover placement="top-start" title="" trigger="hover">
									<img class="sign-in-list-page__img-thumb" :src="item" alt="" slot="reference">
									<img class="sign-in-list-page__img-preview" :src="item" alt="">
								</el-popover>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="content" label="内容" width="300">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover" v-if="scope.row.content">
							<div
								class="sign-in-list-page__cell-clamp"
								slot="reference"
							>{{ scope.row.content }}</div>
							<div class="sign-in-list-page__popover-content">{{ scope.row.content }}</div>
						</el-popover>
						<div v-else> - </div>
					</template>
				</el-table-column>
				<el-table-column prop="author" label="作者" width="100"></el-table-column>
				<el-table-column prop="platform" label="来源" width="100"></el-table-column>
				<el-table-column prop="pageViews" label="浏览量" width="100"></el-table-column>
				<el-table-column prop="sort" label="排序" width="80"></el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
				<el-table-column prop="status" label="是否启用" width="100" fixed="right">
					<template slot-scope="scope">
						<el-switch
							v-model="scope.row.status"
							@change="change(scope.row)"
							:disabled="!isAuth('materialsList:update')"
							:active-value="1"
							:inactive-value="2"
							active-color="#13ce66"
							inactive-color="#ff4949"
						></el-switch>
					</template>
				</el-table-column>
			</el-table>
			<div class="sign-in-list-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="limit"
					:current-page="page"
					layout="total,sizes, prev, pager, next,jumper"
					:total="tableData.totalCount"
				></el-pagination>
			</div>
		</div>

		<el-dialog title="任务拒绝" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">拒绝理由：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入拒绝理由"></el-input>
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
						id: 0,
						name: '全部'
					},
					{
						id: 1,
						name: '发起中'
					},
					{
						id: 2,
						name: '匹配成功'
					},
					{
						id: 3,
						name: '取消约玩'
					}
				],
				status: 0,
				maxMoney: '',
				minMoney: '',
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
				classifyIdT: '',
				parentId:-1,
				classifyIds: [],
				classifyIdEr:[{
						title:'全部',
						wordId:-1
					}],
				startTime:'',
				endTime:'',
				statusT: '',
				states1: [{
						label: '全部',
						value: ''
					},
				
					{
						label: '上架',
						value: 1
					},
					{
						label: '下架',
						value: 2
					},
				],
				
				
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
				this.classifyIdT = ''
				this.parentId =-1
				this.userName = ''
				this.maxMoney = ''
				this.minMoney = ''
				this.startTime = ''
				this.endTime = ''
				this.statusT = ''
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				// if(this.times){}
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('word/selectWordList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'bannerId':this.classifyIdT,
						'parentId': this.parentId,
						'title': this.minMoney,
						'content':this.maxMoney,
						'status':this.statusT,
						'startTime':this.startTime,
						'endTime':this.endTime,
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
			},
			// 内容分类 一级
			dataSelectW() {
				this.$http({
					url: this.$http.adornUrl('banner/selectBannerPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 50,
						'state': '',
						'classify': 1,
					})
				}).then(({
					data
				}) => {
					this.classifyIds = []
					let returnData = data.data.list;
					var arr = []
					for(var i in returnData){
						if(returnData[i].id!=1){
							arr.push(returnData[i])
						}
					}
					this.classifyIds = arr
				})
			},
			selectW(){
				this.parentId = -1
				this.articleSelect()
				this.dataSelect()
			},
			// 二级
			articleSelect() {
				this.$http({
					url: this.$http.adornUrl('word/selectWordList'),
					method: 'get',
					params: this.$http.adornParams({
						'bannerId': this.classifyIdT,
						'title': '',
						'content': '',
						'page': 1,
						'limit': 50,
						'parentId': 0
			
					})
				}).then(({
					data
				}) => {
					var datas = {
						title:'全部',
						wordId:-1
					}
					let returnData = data.data;
					this.classifyIdEr =[datas,...returnData.list] 
				})
			},
			// 是否启用
			change(row) {
				this.$http({
					url: this.$http.adornUrl('word/updateWord'),
					method: 'post',
					data: this.$http.adornData(row)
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
								this.dataSelect()
							}
						})
					}
					
				})
			},
		},
		mounted() {
			this.dataSelect()
			this.dataSelectW()
		}
	};
</script>

<style scoped>
.sign-in-list-page {
	overflow-x: hidden;
}

.sign-in-list-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.sign-in-list-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.sign-in-list-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.sign-in-list-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.sign-in-list-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.sign-in-list-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.sign-in-list-page__filter-input {
	width: 200px;
}

.sign-in-list-page__filter-select {
	width: 150px;
}

.sign-in-list-page__filter-date {
	width: 160px;
}

.sign-in-list-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.sign-in-list-page__table-card {
	margin-bottom: 0;
}

.sign-in-list-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.sign-in-list-page__cell-clamp {
	display: -webkit-box;
	-webkit-box-orient: vertical;
	-webkit-line-clamp: 3;
	overflow: hidden;
	max-height: 80px;
}

.sign-in-list-page__popover-content {
	width: 300px;
}

.sign-in-list-page__img-wrap {
	display: inline-block;
	margin: 3px;
}

.sign-in-list-page__img-thumb {
	width: 50px;
	height: 50px;
	object-fit: cover;
	border-radius: 4px;
}

.sign-in-list-page__img-preview {
	width: 300px;
	height: auto;
}

.sign-in-list-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.sign-in-list-page >>> .el-table td,
.sign-in-list-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.sign-in-list-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.sign-in-list-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.sign-in-list-page >>> .el-input__inner:focus,
.sign-in-list-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.sign-in-list-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.sign-in-list-page__filter-item {
		width: 100%;
	}

	.sign-in-list-page__filter-input,
	.sign-in-list-page__filter-select,
	.sign-in-list-page__filter-date {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.sign-in-list-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
