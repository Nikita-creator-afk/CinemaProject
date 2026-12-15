<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Кинопрокат — Сеансы</title>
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
    <div class="card">
        <h2>Список сеансов</h2>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Фильм</th>
                    <th>Начало</th>
                    <th>Зал</th>
                    <th>Цена</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${pageBean.list}" var="s">
                    <tr>
                        <td>${s.sessionId}</td>
                        <td>${s.movieTitle}</td>
                        <td>${s.formattedStartTime}</td>
                        <td>${s.hallNumber}</td>
                        <td>${s.price} ₽</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <div class="pagination">
            <c:choose>
                <c:when test="${pageBean.hasPrev}">
                    <a href="${pageContext.request.contextPath}/sessions?page=${pageBean.currentPage - 1}">← Назад</a>
                </c:when>
                <c:otherwise>
                    <span class="disabled">← Назад</span>
                </c:otherwise>
            </c:choose>

            <span class="page-info">
                Страница ${pageBean.currentPage} из ${pageBean.totalPages}
                (всего ${pageBean.totalCount})
            </span>

            <c:choose>
                <c:when test="${pageBean.hasNext}">
                    <a href="${pageContext.request.contextPath}/sessions?page=${pageBean.currentPage + 1}">Вперёд →</a>
                </c:when>
                <c:otherwise>
                    <span class="disabled">Вперёд →</span>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

    <div style="text-align: right;">
        <a href="${pageContext.request.contextPath}/sessions/add" class="btn btn-primary">+ Добавить сеанс</a>
    </div>
</div>

</body>
</html>