<#macro layout title>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WorkSpace</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<#include "includes/header.ftl">

<main class="main">
    <div class="container">
        <#if message??>
        <div class="alert alert-success">
            ${message}
            <button class="alert-close" onclick="this.parentElement.style.display='none'">×</button>
        </div>
    </#if>
    <#if error??>
    <div class="alert alert-error">
        ${error}
        <button class="alert-close" onclick="this.parentElement.style.display='none'">×</button>
    </div>
</#if>

<#nested/>
</div>
</main>

<#include "includes/footer.ftl">

<script src="/js/main.js"></script>
</body>
</html>
</#macro>