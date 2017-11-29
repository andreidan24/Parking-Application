$(document).ready(function() {
	$("#submit").click(function() {
		var userName = $("#userName").val();
		var password = $("#password").val();

		if (userName === "" || password === "") {
			swal({
				title : "Error!",
				text : "You didn't complete one of the fields",
				type : "error",
				confirmButtonText : "OK"
			});
			return false;
		}

		authenticate(userName, password);
	});
});

function authenticate(userName, password) {
	$.ajax({
		type : "POST",
		url : "http://localhost:8080/FortechWallet/services/login",
		dataType : 'json',
		contentType : 'application/json',
		data : '{"user_name": "' + userName + '", "password" : "' + password + '"}',
		success : function(result) {
			if (result.success == true) {
				role = result.user.role.name;
				localStorage.setItem("token", result.data);
				localStorage.setItem("user", result.user.user_id);
				window.location.href = "http://localhost:8080/home.html";
			} else {
				swal({
					title : "Error!",
					text : "Incorect authentification data",
					type : "error",
					confirmButtonText : "OK"
				});
			}
		},
		error : function(result) {
			swal({
				title : "Error!",
				text : "Incorect authentification data",
				type : "error",
				confirmButtonText : "OK"
			});
		}
	})
}