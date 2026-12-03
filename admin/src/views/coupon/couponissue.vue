<template>
	<div class="couponissue-page">
		<div class="nf-page-hero">
			<span class="nf-page-badge">营销管理</span>
			<h1 class="couponissue-page__title">已发布优惠券</h1>
			<p class="couponissue-page__desc">管理已发布的团购券、积分兑换券与新人券，支持按台球馆与优惠券名称筛选</p>
		</div>

		<div class="nf-filter-card">
			<div class="couponissue-page__filter-header">筛选条件</div>
			<div class="couponissue-page__filter-body">
				<div class="couponissue-page__filter-item">
					<span class="couponissue-page__filter-label">台球馆名称</span>
					<el-input
						class="couponissue-page__filter-input"
						@keydown.enter.native="refresh"
						clearable
						placeholder="请输入台球馆名称"
						v-model="store_nameT"
					></el-input>
				</div>
				<div class="couponissue-page__filter-item">
					<span class="couponissue-page__filter-label">优惠券名称</span>
					<el-input
						class="couponissue-page__filter-input"
						@keydown.enter.native="refresh"
						clearable
						placeholder="请输入优惠券名称"
						v-model="coupon_nameT"
					></el-input>
				</div>
				<div class="couponissue-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="refresh">刷新</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<div class="couponissue-page__tabs">
			<el-tabs v-model="activeName" @tab-click="handleClick">
				<el-tab-pane label="团购券" name="first">
					<div class="nf-table-card couponissue-page__table-card">
						<el-table v-loading="tableDataLoading" :data="tableData.content" stripe>
							<el-table-column prop="couponIssueId" label="编号" width="80" fixed="left">
							</el-table-column>
							<el-table-column prop="type" label="券类型" fixed="left">
								<template slot-scope="scope">
									<span v-if="scope.row.couponType == 1">优惠券</span>
									<span v-if="scope.row.couponType == 2">实物</span>
								</template>
							</el-table-column>
							<el-table-column prop="tearoom.tearoomName" label="台球馆名称" width="160">
							</el-table-column>
							<el-table-column prop="goodsList.goodsName" label="台球桌名称" width="250">
								<template slot-scope="scope">
									<div v-if="scope.row.goodsList">
										<span v-for="(item,index) in scope.row.goodsList" :key="index">
											{{item.goodsName}};
										</span>
									</div>
								</template>
							</el-table-column>
							<el-table-column prop="couponName" label="优惠券名称" width="150" fixed="left">
							</el-table-column>
							<el-table-column prop="issueNumber" label="发布数量">
							</el-table-column>
							<el-table-column prop="remainNumber" label="剩余数量">
							</el-table-column>
							<el-table-column prop="hour" label="使用时长">
							</el-table-column>
							<el-table-column prop="minHour" label="最低使用时长(小时)">
							</el-table-column>
							<el-table-column prop="validDay" label="有效期限(天)">
							</el-table-column>
							<el-table-column prop="teamRule" label="使用规则" width="250">
								<template slot-scope="scope">
									<el-popover placement="top-start" title="" trigger="hover">
										<div class="couponissue-page__text-clamp" slot="reference">
											{{scope.row.teamRule}}
										</div>
										<div class="couponissue-page__popover-body">{{scope.row.teamRule}}</div>
									</el-popover>
								</template>
							</el-table-column>
							<el-table-column prop="buyRule" label="购买须知" width="250">
								<template slot-scope="scope">
									<el-popover placement="top-start" title="" trigger="hover">
										<div class="couponissue-page__text-clamp" slot="reference">
											{{scope.row.buyRule}}
										</div>
										<div class="couponissue-page__popover-body">{{scope.row.buyRule}}</div>
									</el-popover>
								</template>
							</el-table-column>
							<el-table-column label="状态">
								<template slot-scope="scope">
									<el-switch v-model="scope.row.status"
										@change="change(scope.row.couponIssueId,scope.row.status)" :active-value="openValue"
										:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
									</el-switch>
								</template>
							</el-table-column>
							<el-table-column prop="createTime" label="创建时间" width="150">
							</el-table-column>
							<el-table-column label="操作" width="150" fixed="right">
								<template slot-scope="scope">
									<el-button :disabled="!isAuth('coupon:add')" size="mini" type="primary"
										class="couponissue-page__action-btn" @click="songCoupon(scope.row)">赠送优惠券</el-button>
									<el-button size="mini" type="danger" :disabled="!isAuth('couponissue:delete')"
										class="couponissue-page__action-btn" @click="shopdeletes(scope.row)">删除
									</el-button>
								</template>
							</el-table-column>
						</el-table>
						<div class="couponissue-page__pagination">
							<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
								:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
								layout="total,sizes, prev, pager, next" :total="tableData.totalElements">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>
				<el-tab-pane label="积分兑换券" name="second">
					<div class="nf-table-card couponissue-page__table-card">
						<el-table v-loading="tableDataLoading" :data="tableData.content" stripe>
							<el-table-column prop="couponIssueId" label="编号" width="80">
							</el-table-column>
							<el-table-column prop="type" label="券类型">
								<template slot-scope="scope">
									<span v-if="scope.row.couponType == 1">优惠券</span>
									<span v-if="scope.row.couponType == 2">实物</span>
								</template>
							</el-table-column>
							<el-table-column prop="tearoom.tearoomName" label="台球馆名称" width="160">
							</el-table-column>
							<el-table-column prop="goodsList.goodsName" label="台球馆名称" width="250">
								<template slot-scope="scope">
									<div v-if="scope.row.goodsList">
										<span v-for="(item,index) in scope.row.goodsList" :key="index">
											{{item.goodsName}};
										</span>
									</div>
								</template>
							</el-table-column>
							<el-table-column prop="couponName" label="优惠券名称" width="150">
							</el-table-column>
							<el-table-column prop="issueNumber" label="发布数量">
							</el-table-column>
							<el-table-column prop="remainNumber" label="剩余数量">
							</el-table-column>
							<el-table-column prop="integral" label="兑换积分">
							</el-table-column>
							<el-table-column prop="hour" label="使用时长">
							</el-table-column>
							<el-table-column prop="minHour" label="最低使用时长(小时)">
							</el-table-column>
							<el-table-column prop="validDay" label="有效期限(天)">
							</el-table-column>
							<el-table-column prop="teamRule" label="使用规则" width="250">
								<template slot-scope="scope">
									<el-popover placement="top-start" title="" trigger="hover">
										<div class="couponissue-page__text-clamp" slot="reference">
											{{scope.row.teamRule}}
										</div>
										<div class="couponissue-page__popover-body">{{scope.row.teamRule}}</div>
									</el-popover>
								</template>
							</el-table-column>
							<el-table-column prop="buyRule" label="购买须知" width="250">
								<template slot-scope="scope">
									<el-popover placement="top-start" title="" trigger="hover">
										<div class="couponissue-page__text-clamp" slot="reference">
											{{scope.row.buyRule}}
										</div>
										<div class="couponissue-page__popover-body">{{scope.row.buyRule}}</div>
									</el-popover>
								</template>
							</el-table-column>
							<el-table-column label="状态">
								<template slot-scope="scope">
									<el-switch v-model="scope.row.status"
										@change="change(scope.row.couponIssueId,scope.row.status)" :active-value="openValue"
										:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
									</el-switch>
								</template>
							</el-table-column>
							<el-table-column prop="createTime" label="创建时间" width="150">
							</el-table-column>
							<el-table-column label="操作" width="150">
								<template slot-scope="scope">
									<el-button :disabled="!isAuth('coupon:add')" size="mini" type="primary"
										class="couponissue-page__action-btn" @click="songCoupon(scope.row)">赠送优惠券</el-button>
									<el-button size="mini" type="danger" :disabled="!isAuth('couponissue:delete')"
										class="couponissue-page__action-btn" @click="shopdeletes(scope.row)">删除
									</el-button>
								</template>
							</el-table-column>
						</el-table>
						<div class="couponissue-page__pagination">
							<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
								:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
								layout="total,sizes, prev, pager, next" :total="tableData.totalElements">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>
				<el-tab-pane label="新人券" name="three">
					<div class="nf-table-card couponissue-page__table-card">
						<el-table v-loading="tableDataLoading" :data="tableData.content" stripe>
							<el-table-column prop="couponIssueId" label="编号" width="80">
							</el-table-column>
							<el-table-column prop="type" label="券类型">
								<template slot-scope="scope">
									<span v-if="scope.row.couponType == 1">优惠券</span>
									<span v-if="scope.row.couponType == 2">实物</span>
								</template>
							</el-table-column>
							<el-table-column prop="tearoom.tearoomName" label="台球馆名称" width="160">
							</el-table-column>
							<el-table-column prop="goodsList.goodsName" label="台球馆名称" width="250">
								<template slot-scope="scope">
									<div v-if="scope.row.goodsList">
										<span v-for="(item,index) in scope.row.goodsList" :key="index">
											{{item.goodsName}};
										</span>
									</div>
								</template>
							</el-table-column>
							<el-table-column prop="couponName" label="优惠券名称" width="150">
							</el-table-column>
							<el-table-column prop="issueNumber" label="发布数量">
							</el-table-column>
							<el-table-column prop="remainNumber" label="剩余数量">
							</el-table-column>
							<el-table-column prop="hour" label="使用时长">
							</el-table-column>
							<el-table-column prop="minHour" label="最低使用时长(小时)">
							</el-table-column>
							<el-table-column prop="validDay" label="有效期限(天)">
							</el-table-column>
							<el-table-column prop="teamRule" label="使用规则" width="250">
								<template slot-scope="scope">
									<el-popover placement="top-start" title="" trigger="hover">
										<div class="couponissue-page__text-clamp" slot="reference">
											{{scope.row.teamRule}}
										</div>
										<div class="couponissue-page__popover-body">{{scope.row.teamRule}}</div>
									</el-popover>
								</template>
							</el-table-column>
							<el-table-column prop="buyRule" label="购买须知" width="250">
								<template slot-scope="scope">
									<el-popover placement="top-start" title="" trigger="hover">
										<div class="couponissue-page__text-clamp" slot="reference">
											{{scope.row.buyRule}}
										</div>
										<div class="couponissue-page__popover-body">{{scope.row.buyRule}}</div>
									</el-popover>
								</template>
							</el-table-column>
							<el-table-column label="状态">
								<template slot-scope="scope">
									<el-switch v-model="scope.row.status"
										@change="change(scope.row.couponIssueId,scope.row.status)" :active-value="openValue"
										:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
									</el-switch>
								</template>
							</el-table-column>
							<el-table-column prop="createTime" label="创建时间" width="150">
							</el-table-column>
							<el-table-column label="操作" width="150">
								<template slot-scope="scope">
									<el-button :disabled="!isAuth('coupon:add')" size="mini" type="primary"
										class="couponissue-page__action-btn" @click="songCoupon(scope.row)">赠送优惠券</el-button>
									<el-button size="mini" type="danger" :disabled="!isAuth('couponissue:delete')"
										class="couponissue-page__action-btn" @click="shopdeletes(scope.row)">删除
									</el-button>
								</template>
							</el-table-column>
						</el-table>
						<div class="couponissue-page__pagination">
							<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
								:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
								layout="total,sizes, prev, pager, next" :total="tableData.totalElements">
							</el-pagination>
						</div>
					</div>
				</el-tab-pane>

				<!-- 修改-->
				<el-dialog title="修改" :visible.sync="dialogFormVisible" center>
					<el-form :model="form">
						<el-form-item label="状态：" :label-width="formLabelWidth">
							<el-radio-group v-model="form.status">
								<el-radio :label="1">开启</el-radio>
								<el-radio :label="2">关闭</el-radio>
							</el-radio-group>
						</el-form-item>
						<el-form-item label="限量：" :label-width="formLabelWidth">
							<el-radio-group v-model="form.isLimit">
								<el-radio :label="1">限量</el-radio>
								<el-radio :label="2">不限量</el-radio>
							</el-radio-group>
						</el-form-item>
					</el-form>
					<div slot="footer" class="dialog-footer">
						<el-button @click="dialogFormVisible = false">取 消</el-button>
						<el-button type="primary" @click="amendNoticeTo()">确 定</el-button>
					</div>
				</el-dialog>
				<!-- 赠送优惠券-->
				<el-dialog title="赠送优惠券" :visible.sync="dialogFormVisible0" center>
					<div class="couponissue-page__dialog-row">
						<span class="couponissue-page__dialog-label">赠送类型：</span>
						<el-radio-group v-model="types">
							<el-radio :label="1">指定用户</el-radio>
							<el-radio :label="2">所有用户</el-radio>
						</el-radio-group>
					</div>
					<div v-if="types==1" class="couponissue-page__dialog-row couponissue-page__dialog-row--tag">
						<span class="couponissue-page__dialog-label">选择用户：</span>
						<el-tag :key="j" v-for="(tag,j) in userNameList" closable :disable-transitions="false"
							@close="couponIdClose1(tag,j)">
							{{tag}}
						</el-tag>
						<el-button class="button-new-tag" size="small" @click="couponIdBtn1(couponIds)">添加</el-button>
					</div>

					<div slot="footer" class="dialog-footer">
						<el-button @click="dialogFormVisible0 = false">取 消</el-button>
						<el-button type="primary" @click="songNoticeTo()">确 定</el-button>
					</div>
				</el-dialog>
				<!-- 用户列表 -->
				<el-dialog title="用户列表" :visible.sync="dialogFormVisible5" center>
					<div class="couponissue-page__dialog-filters">
						<div class="couponissue-page__filter-item">
							<span class="couponissue-page__filter-label">邀请人邀请码</span>
							<el-input class="couponissue-page__filter-input" @keydown.enter.native="select1" clearable
								placeholder="请输入邀请人邀请码" v-model="inviterCode">
							</el-input>
						</div>
						<div class="couponissue-page__filter-item">
							<span class="couponissue-page__filter-label">手机号</span>
							<el-input class="couponissue-page__filter-input" @keydown.enter.native="select1" clearable
								placeholder="请输入手机号" v-model="phone">
							</el-input>
						</div>
						<div class="couponissue-page__filter-item">
							<span class="couponissue-page__filter-label">昵称</span>
							<el-input class="couponissue-page__filter-input" @keydown.enter.native="select1" clearable
								placeholder="请输入昵称" v-model="nickName">
							</el-input>
						</div>
						<div class="couponissue-page__filter-item">
							<span class="couponissue-page__filter-label">开始时间</span>
							<el-date-picker class="couponissue-page__filter-date" v-model="startTime" align="right"
								type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
							</el-date-picker>
						</div>
						<div class="couponissue-page__filter-item">
							<span class="couponissue-page__filter-label">截止时间</span>
							<el-date-picker class="couponissue-page__filter-date" v-model="endTime" align="right"
								type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
							</el-date-picker>
						</div>
						<div class="couponissue-page__filter-actions">
							<el-button size="mini" type="primary" icon="el-icon-search" @click="select1">查询</el-button>
							<el-button size="mini" type="primary" icon="el-icon-refresh-left" @click="cleans1">重置</el-button>
							<el-button :disabled="xzList.length <= 0" size="mini" type="primary" @click="closes1()">确定</el-button>
						</div>
					</div>
					<el-table v-loading="tableDataLoading1" @selection-change="changeFun1" :data="userData.list" stripe>
						<el-table-column type="selection" fixed>
						</el-table-column>
						<el-table-column fixed prop="userId" label="id" width="80">
						</el-table-column>
						<el-table-column fixed prop="userName" label="昵称" width="120">
							<template slot-scope="scope">
								<span class="couponissue-page__link" @click="updates(scope.row)">
									{{ scope.row.userName ? scope.row.userName : '未设置' }}
								</span>
							</template>
						</el-table-column>
						<el-table-column label="图像">
							<template slot-scope="scope">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40" height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</template>
						</el-table-column>
						<el-table-column prop="phone" label="手机号">
							<template slot-scope="scope">
								<span class="couponissue-page__link" @click="updates(scope.row)">
									{{ scope.row.phone ? scope.row.phone : '未绑定' }}
								</span>
							</template>
						</el-table-column>
						<el-table-column prop="phone" label="邀请人邀请码">
							<template slot-scope="scope">
								<span>{{ scope.row.inviterCode ? scope.row.inviterCode : '-' }}</span>
							</template>
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					</el-table>
					<div class="couponissue-page__pagination">
						<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
							:page-sizes="[10, 20, 30, 50, 100]" :page-size="size1" :current-page="page1"
							layout="total,sizes, prev, pager, next,jumper" :total="userData.totalCount">
						</el-pagination>
					</div>
				</el-dialog>
				<!-- 定时赠送弹框 -->
				<el-dialog title="定时赠送弹框" :visible.sync="dialogFormVisible6" center>
					<div class="couponissue-page__dialog-row">
						<span class="couponissue-page__dialog-label">赠送时间：</span>
						<el-date-picker class="couponissue-page__filter-date" v-model="startTime" align="right"
							type="datetime" format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss"
							placeholder="选择赠送时间">
						</el-date-picker>
					</div>
					<div slot="footer" class="dialog-footer">
						<el-button @click="dialogFormVisible6 = false">取 消</el-button>
						<el-button type="primary" @click="zengsongNotice()">确 定</el-button>
					</div>
				</el-dialog>
			</el-tabs>
		</div>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				activeName: 'first',
				size: 10,
				page: 1,
				form: {
					couponId: '',
					couponIssueId: '',
					couponName: '',
					createTime: '',
					endTime: '',
					isLimit: '',
					issueNumber: '',
					remainNumber: '',
					startTime: '',
					status: '',
					type: '',
					createTime: ''
				},
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
				typeT: 1,
				store_nameT: '',
				coupon_nameT: '',
				openValue: 1,
				closeValue: 0,
				
				dialogFormVisible0: false,
				dialogFormVisible5: false,
				userData: [],
				types: '',
				userIdList: [],
				userNameList: [],
				xzList: [],
				couponIds:[],
				size1: 10,
				page1: 1,
				type: 1,
				types: '',
				phone: '',
				nickName: '',
				member: -1,
				memberList: [{
						value: -1,
						title: '全部'
					},
					{
						value: 0,
						title: '否'
					},
					{
						value: 1,
						title: '是'
					},
				],
				inviterCode: '',
				startTime: '',
				endTime: '',
				tableDataLoading1:false,
				couponType:'',
				checkBoxData:[],
				dialogFormVisible6:false,
				
			}
		},
		methods: {
			handleClick(tab, event) {
				if (tab._props.label == '团购券') {
					this.page = 1
					this.size = 10
					this.typeT = 1
					this.dataSelect()
				}
				if (tab._props.label == '积分兑换券') {
					this.page = 1
					this.size = 10
					this.typeT = 2
					this.dataSelect()
				}
				if (tab._props.label == '新人券') {
					this.page = 1
					this.size = 10
					this.typeT = 3
					this.dataSelect()
				}
			},
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleSizeChange2(val) {
				this.size1 = val;
				this.dataSelect1()
			},
			handleCurrentChange2(val) {
				this.page1 = val;
				this.dataSelect1()
			},
			// 刷新
			refresh() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.store_nameT = ''
				this.coupon_nameT = ''
				this.dataSelect()
			},
			// 删除优惠券
			shopdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('selfCouponIssue/delete'),
						method: 'get',
						params: this.$http.adornParams({
							'id': row.couponIssueId
						})
					}).then(({
						data
					}) => {
						if (data && data.status == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}
					})
				}).catch(() => {})
			},
			// 修改
			amend(index, row) {
				console.log(row);
				this.dialogFormVisible = true
				this.form.couponId = row.coupon_id,
					this.form.couponIssueId = row.coupon_issue_id,
					this.form.isLimit = row.is_limit,
					this.form.status = row.status
			},
			// 修改
			amendNoticeTo() {
				if (this.form.status == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择状态',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl2('/admin/coupon/edit_fabu_coupon'),
					method: 'post',
					data: this.$http.adornData({
						'fabu_coupon_id': this.form.couponIssueId,
						'is_limit': this.form.isLimit,
						'status': this.form.status,
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
					this.dialogFormVisible = false
				})
			},
			//获取已发布优惠券数据
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('selfCouponIssue/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page-1,
						'size': this.size,
						'couponName': this.coupon_nameT,
						'tearoomName': this.store_nameT,
						'type': this.typeT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 上下架
			change(id, type) {
				let types = type
				this.$http({
					url: this.$http.adornUrl('selfCouponIssue/update'),
					method: 'post',
					data: this.$http.adornData({
						'couponIssueId': id,
						'status': types
					})
				}).then(({
					data
				}) => {
					if (data && data.status == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
						})
						this.dataSelect()
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
						})
						this.dataSelect()
					}
				})
			},
			// 赠送优惠券
			songCoupon(row) {
				this.couponType = row.couponType
				this.userIdList = []
				this.couponIds = [row.couponIssueId]
				this.userNameList = []
				this.couponIdList = []
				// this.types = ''
				this.dialogFormVisible0 = true
			},
			// 赠送优惠券
			songNoticeTo() {
			
				if (this.types == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择赠送类型',
						type: 'warning'
					});
					return
				}
				if (this.types == 1) {
					if (this.userIdList.length == 0) {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请选择用户',
							type: 'warning'
						});
						return
					}
				}
			
				
				var userIdList = this.userIdList.toString()
				var couponIds = this.couponIds.toString()
				this.$http({
					url: this.$http.adornUrl('selfCouponUser/sendUserCoupon'),
					method: 'post',
					params: this.$http.adornParams({
						'userIds': userIdList,
						'couponIds': couponIds,
						'type': this.types,
						'couponType':this.couponType,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0 || data.status == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
			
								this.dataSelect()
							}
						})
						this.dialogFormVisible0 = false
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}
			
				})
			},
			// 获取用户数据列表
			dataSelect1() {
				// let phone = -1
				// if (this.phone) {
				// 	phone = this.phone
				// }
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'member': this.member,
						'userName': this.nickName,
						'inviterCode': this.inviterCode,
						'startTime': this.startTime,
						'endTime':this.endTime,
						'isAuthentication': -1,
						'phone': this.phone,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.userData = returnData
				})
			},
			// 查询
			select1() {
				this.page = 1
				this.dataSelect1()
			},
			// 重置
			cleans1() {
				this.startTime = ''
				this.endTime = ''
				this.page = 1
				this.phone = ''
				this.member = -1
				this.nickName = ''
				this.inviterCode = ''
				this.dataSelect1()
			},
			// 确定选中
			queding(row) {
				this.userName = row.userName
				this.userId = row.userId
				this.dialogFormVisible2 = false
			},
			// 打开用户列表
			couponIdBtn1(rows) {
				this.startTime = ''
				this.endTime = ''
				this.page = 1
				this.phone = ''
				this.member = -1
				this.nickName = ''
				this.inviterCode = ''
				this.dataSelect1()
			
				this.dialogFormVisible5 = true
			},
			// 删除用户
			couponIdClose1(ietm, index) {
				console.log('index', index, 'ietm', ietm, this.userIdList.length)
				if (this.userIdList.length < 2) {
					this.$message({
						title: '提示',
						type: 'error',
						duration: 1800,
						message: '最少需要选中一个用户',
						type: 'warning'
					});
					return
				} else {
					this.userIdList.splice(index, 1)
					this.userNameList.splice(index, 1)
				}
			},
			// 多选用户
			changeFun1(val) {
				console.log('多选', val)
				this.xzList = val
			},
			closes1(id) {
				this.isCoupon = 1
				// var userIdList = []
				// var userNameList = []
				for (var i in this.xzList) {
					this.userIdList.push(this.xzList[i].userId)
					this.userNameList.push(this.xzList[i].userName)
				}
				// this.userIdList = userIdList
				// this.userNameList = userNameList
				this.dialogFormVisible5 = false
			},
			changeFunzs(val){
				this.checkBoxData = val
			},
			// 定时赠送 弹框
			zengsongBtn(){
				this.dialogFormVisible6 = true
			},
			// 确实 定时赠送
			zengsongNotice(){
				this.dialogFormVisible6 = false
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.couponissue-page {
	overflow-x: hidden;
}

.couponissue-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.couponissue-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.couponissue-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.couponissue-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.couponissue-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.couponissue-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.couponissue-page__filter-input {
	width: 150px;
}

.couponissue-page__filter-date {
	width: 160px;
}

.couponissue-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.couponissue-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.couponissue-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: var(--nf-border, #e8eaed);
}

.couponissue-page__tabs >>> .el-tabs__item.is-active {
	color: var(--nf-brand, #ff3530);
}

.couponissue-page__tabs >>> .el-tabs__active-bar {
	background-color: var(--nf-brand, #ff3530);
}

.couponissue-page__table-card {
	margin-bottom: 0;
	margin-top: 0;
}

.couponissue-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.couponissue-page__action-btn {
	margin: 3px;
}

.couponissue-page__text-clamp {
	display: -webkit-box;
	-webkit-box-orient: vertical;
	-webkit-line-clamp: 3;
	overflow: hidden;
	max-height: 80px;
}

.couponissue-page__popover-body {
	width: 500px;
	height: auto;
}

.couponissue-page__link {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.couponissue-page__dialog-row {
	margin: 5px 0;
}

.couponissue-page__dialog-row--tag {
	margin: 10px 0;
}

.couponissue-page__dialog-label {
	display: inline-block;
	width: 200px;
	text-align: right;
}

.couponissue-page__dialog-filters {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 8px 12px;
	margin-bottom: 12px;
}

.couponissue-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.couponissue-page >>> .el-table td,
.couponissue-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.couponissue-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.couponissue-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.couponissue-page >>> .el-input__inner:focus,
.couponissue-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

.couponissue-page >>> .el-tag--medium {
	margin-right: 10px;
}

@media (max-width: 768px) {
	.couponissue-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.couponissue-page__filter-item {
		width: 100%;
	}

	.couponissue-page__filter-input,
	.couponissue-page__filter-date {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.couponissue-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
