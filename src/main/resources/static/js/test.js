$(document)
		.ready(
				function() {

					var userId = 1;

					function handleManagerAction(item, contentDiv) {
						item.addClass('active');
						contentDiv.load('/manager.html');
						$
								.ajax({
									type : "GET",
									url : 'http://localhost:8080/users',
									contentType : 'application/json',
									success : onGetUserList,
									error : function(data) {
										$("body").mLoading('hide');
										console.log(data);
										swal({
											title : "Error!",
											text : "An error has occurred, please contact administrator! ",
											type : "error",
											confirmButtonText : "OK"
										});
									}
								});

					}

					function onGetUserList(response) {
						$("body").mLoading('hide');
						if (response.success === true) {

							var dataArray = response.data, item, rows = [];

							optionsIcon = '<i class="fa fa-cog cog" aria-hidden="true"></i>';
							for (var i = 0; i < dataArray.length; i++) {
								item = dataArray[i];
								rows.push([ item.id, item.firstName,
										item.lastName, item.userName,
										item.gender, item.role.name,
										optionsIcon ]);
							}
						}
						var table = $('#users').DataTable({
							data : rows,
							columns : [ {
								visible : false,
								searchable : false
							}, {
								title : "First Name"
							}, {
								title : "Last name"
							}, {
								title : "Username"
							}, {
								title : "Gender"
							}, {
								title : "Role"
							}, {
								tile : "Options"
							} ]
						});

						$('#users').on('click', 'i', function() {
							var productDiv = $("#user-list");
							data = table.row($(this).parent().parent()).data();
							id = data[0];
							productDiv.find("#id").text(id);
							$("#userName").text(data[3]);
							$("#firstName").text(data[2]);
							$("#lastName").text(data[2]);
							productDiv.attr('user-id', data[0]);

							$("#user-options").modal();
						});

					}

					function deleteUser(userDeleteId) {
						$("body").mLoading('');

						$
								.ajax({
									type : "DELETE",
									url : 'http://localhost:8080/users/'
											+ userDeleteId,
									success : onDeleteUserSuccess,
									error : function(data) {
										$("body").mLoading('hide');
										swal({
											title : "Error!",
											text : "Failure!",
											type : "error",
											confirmButtonText : "Cool"
										});
									}
								});
					}

					function onDeleteUserSuccess(response) {

						if (response.success === true) {
							swal("user deleted !");
						} else {
							swal({
								title : "Error!",
								text : "Failed to delete user!",
								type : "error",
								confirmButtonText : "OK"
							});

						}
						$("body").mLoading('hide');
					}

					$("#delete-user").on('click', function() {
						var details = $("#user-list");
						var userDeleteId = details.attr('user-id');
						deleteUser(userDeleteId);
					});

					function handleCarsAction(item, contentDiv) {
						item.addClass('active');
						contentDiv.load('/car.html');
						$.ajax({
							type : "GET",
							url : 'http://localhost:8080/cars',
							success : onGetCars,
							datatype : 'json',
							contentType : 'application/json',
							error : function(data) {
								$("body").mLoading('hide');
								console.log(data);
								swal({
									title : "Error!",
									text : "Items not found",
									type : "error",
									confirmButtonText : "OK"
								});
							}
						});
					}

					function onGetCars(response) {
						$("body").mLoading('hide');
						if (response.success === true) {

							var dataArray = response.data, item, rows = [], actionIcon = '<i class="fa fa-info info" aria-hidden="true"></i>';

							for (var i = 0; i < dataArray.length; i++) {
								item = dataArray[i];
								rows.push([ item.car_id, item.brand,
										item.model, item.color,
										item.user.userName, item.lot.lot_id,
										actionIcon ]);
							}

							var table = $('#cars').DataTable({
								data : rows,
								columns : [ {
									visible : false,
									searchable : false
								}, {
									title : "Brand"
								}, {
									title : "Model"
								}, {
									title : "Color"
								}, {
									title : "User"
								}, {
									title : "Lot"
								}, {
									title : "Details"
								} ]
							});

							$('#cars').on(
									'click',
									'i',
									function() {
										var carDiv = $("#cars-details");
										data = table.row(
												$(this).parent().parent())
												.data();
										id = data[0];
										carDiv.find("#id").text(id);
										$("#brand").text(data[1]);
										$("#model").text(data[2]);
										$("#lot").text(data[5]);
										$("#user").text(data[4]);
										carDiv.prop('id', data[0]);

										$("#car_view").modal();

									});

						}
					}

					$("#delete-car").on('click', function() {
						var carId = $("#cars-details").prop('id');
						deleteCar(carId);
					});

					function handleUserAction(item, contentDiv) {
						item.addClass('active');
						contentDiv.load('/user.html');
						$
								.ajax({
									type : "GET",
									url : 'http://localhost:8080/users/'
											+ userId,
									success : onGetUserSuccess,
									error : function(data) {
										$("body").mLoading('hide');
										console.log(data);
										swal({
											title : "Error!",
											text : "An error has occurred, please contact administrator! ",
											type : "error",
											confirmButtonText : "OK"
										});
									}
								});
					}

					function onGetUserSuccess(response) {
						$("body").mLoading('hide');
						if (response.success === true) {

							$("#username").text(response.data.userName);
							$("#firstname").text(response.data.firstName);
							$("#lastname").text(response.data.lastName);
							$("#gender").text(response.data.gender);
						}
					}

					function deleteCar(carId) {

						$("body").mLoading('');

						$.ajax({
							type : "DELETE",
							url : 'http://localhost:8080/cars/' + carId,
							contentType : "application/json; charset=utf-8",
							dataType : "json",
							success : onDeleteCarSuccess,
							error : function(data) {
								$("body").mLoading('hide');
								swal({
									title : "Error!",
									text : "Here's my error message!",
									type : "error",
									confirmButtonText : "OK"
								});
							}
						});
					}

					function onDeleteCarSuccess(response) {

						if (response.success === true) {
							swal("Deleted!");
						} else {
							swal({
								title : "Error!",
								text : "Item was not deleted!",
								type : "error",
								confirmButtonText : "OK"
							});

						}
						$("body").mLoading('hide');
					}

					$("#action-list li")
							.on(
									"click",
									function() {
										var action = $(this).attr('action'), contentDiv = $("#content");

										$('#action-list li.active')
												.removeClass('active');

										$('body').mLoading();

										if (action === 'user') {
											handleUserAction($(this),
													contentDiv);
										} else if (action === 'cars') {
											handleCarsAction($(this),
													contentDiv);
										} else if (action === 'manager') {
											handleManagerAction($(this),
													contentDiv);
										} else {
											$(this).addClass('active');
										}
									});

				});