<html>
<head>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f2f2;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 400px;
            margin: 60px auto;
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0px 0px 15px rgba(0,0,0,0.25);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            font-size: 24px;
            color: #333;
        }

        input {
            width: 100%;
            padding: 10px;
            margin-bottom: 15px;
            border-radius: 8px;
            border: 1px solid #999;
            font-size: 14px;
        }

        button {
            width: 100%;
            padding: 10px;
            background: #2196f3;
            color: white;
            font-size: 16px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
        }

        button:hover {
            background: #0b7dda;
        }
    </style>
</head>

<body>

<div class="container">
    <h2>Add Book</h2>

    <form action="${pageContext.request.contextPath}/addBook" method="post">

        Title:
        <input type="text" name="title" required>

        Author:
        <input type="text" name="author" required>

        Total Pages:
        <input type="number" name="totalPages" required>

        Pages Read:
        <input type="number" name="pagesRead" required>

        <button type="submit">Add Book</button>
    </form>
</div>

</body>
</html>
