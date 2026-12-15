<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Кинопрокат — Новый сеанс</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="header">
    <h1>🎬 Кинопрокат</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/sessions">Сеансы</a>
        <a href="${pageContext.request.contextPath}/sessions/add">Добавить сеанс</a>
    </nav>
</div>

<div class="container">
    <div class="card" style="max-width: 600px; margin: 0 auto;">
        <h2>Добавить сеанс</h2>

        <form method="post" action="${pageContext.request.contextPath}/sessions/add">
            <div class="form-group">
                <label>Фильм</label>
                <select name="movieId">
                    <c:forEach items="${movies}" var="m">
                        <option value="${m.movieId}"
                            <c:if test="${form.movieId == m.movieId.toString()}">selected</c:if>>
                            ${m.title} (${m.releaseYear})
                        </option>
                    </c:forEach>
                </select>
                <span class="error">${errors.movieId}</span>
            </div>

            <div class="form-group">
                <label>Дата и время</label>
                <input type="datetime-local" name="startTime" value="${form.startTime}">
                <span class="error">${errors.startTime}</span>
            </div>

            <div class="form-group">
                <label>Номер зала</label>
                <input type="text" name="hallNumber" value="${form.hallNumber}" placeholder="От 1 до 20">
                <span class="error">${errors.hallNumber}</span>
            </div>

            <div class="form-group">
                <label>Цена, ₽</label>
                <input type="text" name="price" value="${form.price}" placeholder="Например, 750">
                <span class="error">${errors.price}</span>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Сохранить</button>
                <a href="${pageContext.request.contextPath}/sessions" class="btn btn-secondary">Отмена</a>
            </div>
        </form>
    </div>
</div>

</body>
</html>