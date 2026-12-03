<template>
	<div class="devicedetails-page">
		<div class="nf-page-hero">
			<div class="devicedetails-page__back" @click="goBack">
				<i class="el-icon-arrow-left"></i>
				<span>返回</span>
			</div>
			<span class="nf-page-badge">商家管理</span>
			<h1 class="devicedetails-page__title">设备列表</h1>
			<p class="devicedetails-page__desc">查看与管理店铺桌台及绑定设备，支持按桌馆类型、桌台名称与状态筛选</p>
		</div>

		<div class="nf-filter-card">
			<div class="devicedetails-page__filter-header">筛选条件</div>
			<div class="devicedetails-page__filter-body">
				<div class="devicedetails-page__filter-item">
					<span class="devicedetails-page__filter-label">桌馆类型</span>
					<el-select
						class="devicedetails-page__filter-select"
						v-model="goodsCategoryT"
						placeholder="请选择桌馆类型"
						@change="select()"
					>
						<el-option
							v-for="item in goodsCategorymain"
							:key="item.value"
							:label="item.label"
							:value="item.value"
						></el-option>
					</el-select>
				</div>
				<div class="devicedetails-page__filter-item">
					<span class="devicedetails-page__filter-label">桌台名称</span>
					<el-input
						class="devicedetails-page__filter-input"
						@keydown.enter.native="select"
						clearable
						placeholder="请输入桌台名称"
						v-model="title"
					></el-input>
				</div>
				<div class="devicedetails-page__filter-item">
					<span class="devicedetails-page__filter-label">桌台状态</span>
					<el-select
						class="devicedetails-page__filter-select"
						v-model="statusT"
						placeholder="请选择桌台状态"
						@change="select()"
					>
						<el-option
							v-for="item in statusmain"
							:key="item.value"
							:label="item.label"
							:value="item.value"
						></el-option>
					</el-select>
				</div>
				<div class="devicedetails-page__filter-actions">
					<el-button size="small" type="primary" icon="el-icon-search" @click="select">查询</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button size="small" type="primary" icon="el-icon-refresh" @click="refresh">刷新</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card devicedetails-page__table-card">
			<el-table v-loading="tableDataLoading" :data="shopData.list" stripe>
				<el-table-column fixed prop="goodsId" label="编号" width="80">
				</el-table-column>
				<el-table-column fixed prop="goodsCoverImage" label="桌台图片">
					<template slot-scope="scope">
						<img class="devicedetails-page__table-img" :src="scope.row.goodsCoverImage" alt="" width="60" height="60">
					</template>
				</el-table-column>
				<el-table-column prop="goodsCategory" label="桌馆类型" width="80">
					<template slot-scope="scope">
						<span class="devicedetails-page__type-billiard" v-if="scope.row.goodsCategory == 1">台球桌</span>
						<span class="devicedetails-page__type-card" v-if="scope.row.goodsCategory == 2">棋牌桌</span>
					</template>
				</el-table-column>
				<el-table-column prop="goodsName" label="桌台名称" width="200">
				</el-table-column>
				<el-table-column prop="counts" label="绑定设备数量" width="80">
				</el-table-column>
				<el-table-column prop="goodsType" label="桌台信息" width="200">
				</el-table-column>
				<el-table-column prop="hourPrice" label="小时价">
					<template slot-scope="scope">
						<span class="devicedetails-page__price">{{ scope.row.hourPrice ? scope.row.hourPrice : 0 | numFilter }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="minutePrice" label="分钟价">
					<template slot-scope="scope">
						<span class="devicedetails-page__price">{{ scope.row.minutePrice ? scope.row.minutePrice : 0 | numFilter }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="cashPledge" label="押金">
					<template slot-scope="scope">
						<span class="devicedetails-page__price">{{ scope.row.cashPledge ? scope.row.cashPledge : 0 | numFilter }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="subscription" label="预约价格">
					<template slot-scope="scope">
						<span class="devicedetails-page__price">{{ scope.row.subscription ? scope.row.subscription : 0 | numFilter }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="yyToken" label="语音播报token" width="200">
				</el-table-column>
				<el-table-column prop="yyId" label="语音播报ID" width="200">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column fixed="right" label="上下架">
					<template slot-scope="scope">
						<el-switch
							v-model="scope.row.status"
							@change="change(scope.row.id, scope.row.status)"
							:active-value="openValue"
							:inactive-value="closeValue"
							active-color="#13ce66"
							inactive-color="#ff4949"
							v-if="scope.row.status == 1 || scope.row.status == 2"
						></el-switch>
						<span class="devicedetails-page__status-cleaning" v-else-if="scope.row.status == 3">清洁中</span>
						<span class="devicedetails-page__status-maintain" v-else-if="scope.row.status == 4">维护中</span>
						<span class="devicedetails-page__status-closed" v-else-if="scope.row.status == 5">已打烊</span>
					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="200">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="updatesshebei(scope.row)">修改设备</el-button>
						<el-button
							size="mini"
							type="primary"
							@click="switchkg(scope.row)"
							:disabled="!isAuth('merchantList:update')"
						>设备详情</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="devicedetails-page__pagination">
				<el-pagination
					@size-change="handleSizeChange1"
					@current-change="handleCurrentChange1"
					:page-sizes="[10, 20, 30, 50, 100]"
					:page-size="size"
					:current-page="page"
					layout="total,sizes, prev, pager, next"
					:total="shopData.totalCount"
				></el-pagination>
			</div>
		</div>

		<el-dialog title="设备清单" :visible.sync="dialogFormVisible10" center width="80%">
			<div>
				<div style="margin-bottom: 10px;">
					<el-button type="primary" size="small" @click="addshebei()" :disabled="!isAuth('devices:add')">添加</el-button>
				</div>
				<el-table :data="tableData">
					<el-table-column prop="roomId" label="编号" width="150">
					</el-table-column>
					<el-table-column prop="roomType" label="设备类型">
						<template slot-scope="scope">
							<span v-if="scope.row.roomType == 2">插座</span>
							<span v-if="scope.row.roomType == 1">设备</span>
						</template>
					</el-table-column>
					<el-table-column prop="roomName" label="设备名称/智能插座名称">
					</el-table-column>
					<el-table-column prop="roomNo" label="设备编号/智能插座mac码">
					</el-table-column>
					<el-table-column label="操作" width="160">
						<template slot-scope="scope">
							<el-button type="primary" size="small" @click="handcilckxiugai(scope.row)" :disabled="!isAuth('devices:update')">修改</el-button>
							<el-button type="warning" size="small" @click="handcilckDel(scope.row)" :disabled="!isAuth('devices:update')">删除</el-button>
						</template>
					</el-table-column>
				</el-table>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible10 = false">取 消</el-button>
				<el-button type="primary" @click="switchamendNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="添加设备" :visible.sync="dialogFormVisible12" center>
			<el-form>
				<el-form-item label="设备类型：" :label-width="formLabelWidth">
					<el-radio-group v-model="roomType">
						<el-radio :label="1">设备</el-radio>
						<el-radio :label="2">插座</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="设备：" :label-width="formLabelWidth" v-if="roomType == 1">
					<el-select v-model="bianhao" placeholder="请选择设备" style="width:250px;" @change="shebeiBtn()">
						<el-option v-for="item in bianhaoList" :key="item.vmsDeviceNo" :label="item.vmsDeviceNote" :value="item.vmsDeviceNo">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="智能插座mac码 ：" :label-width="formLabelWidth" v-if="roomType == 2">
					<el-input style="width:250px;" v-model="bianhao" placeholder="请输入智能插座mac码"></el-input>
				</el-form-item>
				<el-form-item label="智能插座名称 ：" :label-width="formLabelWidth" v-if="roomType == 2">
					<el-input style="width:250px;" v-model="roomName" placeholder="请输入智能插座名称"></el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible12 = false">取 消</el-button>
				<el-button type="primary" @click="handcilckaddshebei()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="修改设备" :visible.sync="dialogFormVisible11" center>
			<el-form :model="couponform">
				<el-form-item label="设备类型：" :label-width="formLabelWidth">
					<el-radio-group v-model="couponform.roomType">
						<el-radio :label="1">设备</el-radio>
						<el-radio :label="2">插座</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="设备：" :label-width="formLabelWidth" v-if="couponform.roomType == 1">
					<el-select v-model="couponform.bianhao" placeholder="请选择设备" style="width:250px;" @change="shebeiBtn()">
						<el-option v-for="item in bianhaoList" :key="item.vmsDeviceNo" :label="item.vmsDeviceNote" :value="item.vmsDeviceNo">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="智能插座mac码 ：" :label-width="formLabelWidth" v-if="couponform.roomType == 2">
					<el-input style="width:250px;" v-model="couponform.bianhao" placeholder="请输入智能插座mac码"></el-input>
				</el-form-item>
				<el-form-item label="智能插座名称 ：" :label-width="formLabelWidth" v-if="couponform.roomType == 2">
					<el-input style="width:250px;" v-model="roomName" placeholder="请输入智能插座名称"></el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible11 = false">取 消</el-button>
				<el-button type="primary" @click="handcilckxiugaishebei()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="修改设备" :visible.sync="dialogFormVisibleshebie" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">设备：</span>
				<el-select v-model="innerCode" placeholder="请选择设备" style="width:250px;">
					<el-option v-for="item in bianhaoList1" :key="item.innerCode" :label="item.vmsGroupName" :value="item.innerCode">
					</el-option>
				</el-select>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleshebie = false">取 消</el-button>
				<el-button type="primary" @click="disposeNoticeToshiebei()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				type: 0,

				tableData: [],
				bianhao: '',
				roomType: '',
				roomName: '',
				couponform: {
					bianhao: '',
					roomType: '',
					equipment_id: '',
					roomName: '',
				},
				formLabelWidth: '200px',
				activeName: 'shop',
				size: 10,
				page: 1,
				id: '',
				shopData: {},

				classDatas: [],
				title: '',
				statusT: 0,
				statusmain: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '上架'
					},
					{
						value: 2,
						label: '下架'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible10: false,
				dialogFormVisible11: false,
				dialogFormVisible12: false,
				openValue: 1,
				closeValue: 2,
				equipment_id: '',
				bianhaoList: [],

				equipment_sn: '',
				merchant_id: '',
				goods_id: '',
				store_id: '',
				dialogFormVisibleshebie: false,

				innerCode: '',
				bianhaoList1: [],
				goodsCategoryT: '',
				goodsCategorymain: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '台球桌'
					},
					{
						value: 2,
						label: '棋牌桌'
					}
				],
				goodsCategory: '',
			}
		},
		filters: {
			numFilter(value) {
				let realVal = ''
				if (!isNaN(value) && value !== '') {
					realVal = parseFloat(value).toFixed(2)
				} else {
					realVal = '--'
				}
				return realVal
			},
			formateDate(time) {
				var date = new Date(time * 1000);
				var Y = date.getFullYear() + '-';
				var M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1) + '-';
				var D = date.getDate() + ' ';
				var h = date.getHours() + ':';
				var m = date.getMinutes() + ':';
				var s = date.getSeconds();
				return Y + M + D + h + m + s;
			}
		},
		methods: {
			goBack() {
				this.$router.back()
			},
			refresh() {
				this.shopSelect()
			},
			handleSizeChange1(val) {
				this.size = val
				this.shopSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.shopSelect()
			},
			select() {
				this.shopSelect()
			},
			cleans() {
				this.title = ''
				this.statusT = 0
				this.typeId = ''
				this.goodsCategoryT = ''
				this.value = []
				this.shopSelect()
			},
			classSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl2('/admin/storegoods/goods_cate'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.classDatas = returnData
				})
			},
			shopSelect() {
				let storeId = this.$route.query.storeId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('goods/selectGoodsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'goodsName': this.title,
						'status': this.statusT,
						'tearoomId': storeId,
						'goodsCategory': this.goodsCategoryT,
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.shopData = returnData
					this.shebeidata = returnData.data
				})
			},
			change(id, type) {
				let types = type
				this.$http({
					url: this.$http.adornUrl2('/admin/goods/edit_goods_status'),
					method: 'get',
					params: this.$http.adornParams({
						'goods_id': id,
						'type': types
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
						})
						this.shopSelect()
					}
				})
			},
			switchkg(row) {
				console.log(row)
				this.goods_id = row.goodsId
				this.innerCode = row.innerCode
				this.goodsCategory = row.goodsCategory
				this.dataSelect()
				this.dialogFormVisible10 = true
			},
			dataSelect() {
				let storeId = this.$route.query.storeId
				this.$http({
					url: this.$http.adornUrl('room/selectRoomList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 20,
						'roomName': '',
						'goodsId': this.goods_id,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.tableData = returnData.list
				})
			},
			switchamendNoticeTo() {
				this.dialogFormVisible10 = false
			},
			shebeiSelect() {
				let storeId = this.$route.query.storeId
				this.$http({
					url: this.$http.adornUrl('room/selectGroup'),
					method: 'get',
					params: this.$http.adornParams({
						'innerCode': this.innerCode,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data.result;
					var arrList = []
					if (returnData[0].devices) {
						for (var i in returnData[0].devices) {
							if (returnData[0].devices[i].vmsDeviceTypeCh == 'DTU' || returnData[0].devices[i]
								.vmsDeviceTypeCh == '核心控制器') {

							} else {
								arrList.push(returnData[0].devices[i])
							}
						}
						this.bianhaoList = arrList
					}

				})
			},
			addshebei() {
				this.bianhao = ''
				this.roomType = 1
				this.shebeiSelect()
				this.dialogFormVisible12 = true
			},
			shebeiBtn() {
				for (var i in this.bianhaoList) {
					if (this.bianhao == this.bianhaoList[i].vmsDeviceNo) {
						this.roomName = this.bianhaoList[i].vmsDeviceTypeCh
					}
					if (this.couponform.bianhao == this.bianhaoList[i].vmsDeviceNo) {
						this.roomName = this.bianhaoList[i].vmsDeviceTypeCh
					}
				}

			},
			handcilckaddshebei() {
				if (this.roomType == 1) {
					if (this.bianhao == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请选择设备',
							type: 'warning'
						});
						return
					}
					if (this.roomType === '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请选择设备类型',
							type: 'warning'
						});
						return
					}
				}
				if (this.roomType == 2) {
					if (this.bianhao === '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入智能插座mac码',
							type: 'warning'
						});
						return
					}
					if (this.roomName === '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入智能插座名称',
							type: 'warning'
						});
						return
					}
				}

				this.$http({
					url: this.$http.adornUrl('room/insertRoom'),
					method: 'post',
					data: this.$http.adornData({
						'goodsId': this.goods_id,
						'roomNo': this.bianhao,
						'roomType': this.roomType,
						'roomName': this.roomName
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
						this.dialogFormVisible12 = false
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
			handcilckxiugai(rows) {
				console.log(rows)
				this.couponform.bianhao = rows.roomNo
				this.couponform.equipment_id = rows.roomId
				this.couponform.roomType = Number(rows.roomType)
				this.roomName = rows.roomName
				this.goods_id = rows.goodsId
				this.shebeiSelect()
				this.dialogFormVisible11 = true
			},
			handcilckxiugaishebei() {
				this.$http({
					url: this.$http.adornUrl('room/updateRoom'),
					method: 'post',
					data: this.$http.adornData({
						'roomId': this.couponform.equipment_id,
						'roomNo': this.couponform.bianhao,
						'roomType': this.couponform.roomType,
						'roomName': this.roomName,
						'goodsId': this.goods_id
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
						this.dialogFormVisible11 = false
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
			handcilckDel(row) {
				this.$confirm(`确定要删除该设备?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('room/deleteRoomById'),
						method: 'post',
						params: this.$http.adornParams({
							'roomId': row.roomId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				})
			},
			updatesshebei(rows) {
				console.log(rows)
				this.shebeiSelect1()
				this.dialogFormVisibleshebie = true
				this.goods_id = rows.goodsId
				this.innerCode = rows.innerCode
			},
			shebeiSelect1() {
				let storeId = this.$route.query.storeId
				this.$http({
					url: this.$http.adornUrl('room/selectGroup'),
					method: 'get',
					params: this.$http.adornParams({
						'innerCode': this.equipment_sn,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data.result;
					this.bianhaoList1 = returnData
				})
			},
			disposeNoticeToshiebei() {
				this.$http({
					url: this.$http.adornUrl('goods/bindInnerCode'),
					method: 'post',
					data: this.$http.adornData({
						'goodsId': this.goods_id,
						'innerCode': this.innerCode,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.shopSelect()
								this.dialogFormVisibleshebie = false
							}
						})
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
		},

		activated() {
			let activeName = this.$route.query.activeName
			this.equipment_sn = this.$route.query.equipment_sn
			this.merchant_id = this.$route.query.merchantId
			this.store_id = this.$route.query.storeId
			if (activeName) {
				this.activeName = activeName
				this.shopSelect()
				this.classSelect()
			}
			this.shopSelect()
		}
	}
</script>
<style scoped>
.devicedetails-page {
	overflow-x: hidden;
}

.devicedetails-page__back {
	display: inline-flex;
	align-items: center;
	gap: 4px;
	margin-bottom: 8px;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	cursor: pointer;
	line-height: 1;
}

.devicedetails-page__back:hover {
	color: var(--nf-brand, #ff3530);
}

.devicedetails-page__title {
	margin: 8px 0 4px;
	font-size: 18px;
	font-weight: 600;
	color: var(--nf-text-primary, #1a2433);
	line-height: 1.4;
}

.devicedetails-page__desc {
	margin: 0;
	font-size: 13px;
	color: var(--nf-text-sub, #909399);
	line-height: 1.5;
}

.devicedetails-page__filter-header {
	margin-bottom: 12px;
	padding-bottom: 8px;
	font-size: 14px;
	font-weight: 500;
	color: var(--nf-text-primary, #1a2433);
	border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.devicedetails-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.devicedetails-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.devicedetails-page__filter-label {
	font-size: 13px;
	color: var(--nf-text-regular, #303133);
	white-space: nowrap;
}

.devicedetails-page__filter-input {
	width: 150px;
}

.devicedetails-page__filter-select {
	width: 150px;
}

.devicedetails-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.devicedetails-page__table-card {
	margin-bottom: 0;
}

.devicedetails-page__pagination {
	margin-top: 16px;
	padding-top: 12px;
	text-align: center;
	border-top: 1px solid var(--nf-border, #e8eaed);
}

.devicedetails-page__table-img {
	border-radius: 4px;
	object-fit: cover;
}

.devicedetails-page__type-billiard {
	color: var(--nf-brand, #ff3530);
}

.devicedetails-page__type-card {
	color: #f56c6c;
}

.devicedetails-page__price {
	color: var(--nf-brand-deep, #fc0600);
}

.devicedetails-page__status-cleaning {
	color: var(--nf-brand, #ff3530);
	cursor: pointer;
}

.devicedetails-page__status-maintain {
	color: orange;
	cursor: pointer;
}

.devicedetails-page__status-closed {
	color: #999;
	cursor: pointer;
}

.devicedetails-page >>> .el-table th {
	background: #f7f8fa !important;
	color: var(--nf-text-regular, #303133);
	font-weight: 500;
}

.devicedetails-page >>> .el-table td,
.devicedetails-page >>> .el-table th.is-leaf {
	border-bottom-color: var(--nf-border, #e8eaed);
}

.devicedetails-page >>> .el-table::before {
	background-color: var(--nf-border, #e8eaed);
}

.devicedetails-page >>> .el-table--striped .el-table__body tr.el-table__row--striped td {
	background: #fafbfc;
}

.devicedetails-page >>> .el-input__inner:focus,
.devicedetails-page >>> .el-textarea__inner:focus {
	border-color: var(--nf-brand, #ff3530);
}

@media (max-width: 768px) {
	.devicedetails-page__filter-body {
		flex-direction: column;
		align-items: stretch;
	}

	.devicedetails-page__filter-item {
		width: 100%;
	}

	.devicedetails-page__filter-input,
	.devicedetails-page__filter-select {
		flex: 1;
		width: auto;
		min-width: 0;
	}

	.devicedetails-page__filter-actions {
		margin-left: 0;
		justify-content: flex-end;
	}
}
</style>
