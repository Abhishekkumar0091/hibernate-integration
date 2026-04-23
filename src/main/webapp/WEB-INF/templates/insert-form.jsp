<html>
<style>
.ta {
	margin: auto;border: 3px solid green; background-color:gray;border-radius:4px
}
td {
	padding: 15px;font-size: 22px;color:white
}
.tb {
	font-size: 19px;width: 250px
}
.bt{
	font-size:20px
}
</style>
<body>
 <form action="save-record" method="post">
  <table class="ta">
	<tr>
	  <td>Enter Student ID</td>
	  <td><input type="text" class='tb' name="id"></td>
	</tr>
	<tr>
	  <td>Enter Student name</td>
	  <td><input type="text" class='tb' name="name"></td>
	</tr>
	<tr>
	  <td>Enter Student course</td>
	  <td><input type="text" class='tb' name="course"></td>
	</tr>
	<tr>
	  <td colspan="2" align="right">
		<button class='bt'>Submit</button>
	  </td>
	</tr>
   </table>
  </form>
 </body>
</html>
