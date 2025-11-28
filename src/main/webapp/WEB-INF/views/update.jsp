<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update</title>
</head>
<body>
<form:form modelAttribute="working" action="${pageContext.request.contextPath}/Controller/update"
           method="post">
  <form:label path="id">Id</form:label>
  <form:input path="id"/>
  <form:errors cssClass="err" path="id"/><br/>
  <form:label path="workingName">Working Name</form:label>
  <form:input path="workingName"/>
  <form:errors cssClass="err" path="workingName"/><br/>
  <form:label path="personName">Person Name</form:label>
  <form:input path="personName"/>
  <form:errors cssClass="err" path="personName"/><br/>
  <form:label path="startDate">Start Date</form:label>
  <input type="date" id="startDate" name="startDate"/><br/>
  <form:label path="duration">Duration</form:label>
  <form:input path="duration"/>
  <form:errors cssClass="err" path="duration"/><br/>
  <form:label path="durationUnit">Duration Unit</form:label>
  <form:input path="durationUnit"/>
  <form:errors cssClass="err" path="durationUnit"/><br/>
  <form:label path="workingDescription">Description</form:label>
  <form:input path="workingDescription"/>
  <form:errors cssClass="err" path="workingDescription"/><br/>
  <form:label path="workingProcess">Process</form:label>
  <form:input path="workingProcess"/>
  <form:errors path="workingProcess" cssClass="err"/><br/>
  <form:label path="workingImage">Image</form:label>
  <form:input path="workingImage"/>
  <form:errors cssClass="err" path="workingImage"/><br/>
  <form:select path="status">
    <form:option value="true" label="Active"/>
    <form:option value="false" label="Inactive"/>
  </form:select>
  <button type="submit">Submit</button>
</form:form>
</body>
</html>
