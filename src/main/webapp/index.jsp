<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <title>Series Lab</title>
    <style>
        body{font-family: Arial, sans-serif; max-width:900px; margin:2rem auto; line-height:1.5}
        fieldset{margin-bottom:1.5rem; border:1px solid #bbb; padding:1rem}
        legend{font-weight:bold}
        label{display:inline-block; width:140px;}
        input{margin:0.25rem 0; padding:4px 6px}
        button{padding:6px 10px; cursor:pointer}
        .note{color:#555; font-size:0.95rem}
    </style>
</head>
<body>
<h2>Compute Function via Power Series</h2>

<form method="post" action="<%=request.getContextPath()%>/app/series">
    <fieldset>
        <legend>Task 1</legend>
        <label>x:</label><input name="x" type="number" step="0.001" value="0.5"/><br/>
        <label>n (terms):</label><input name="n" type="number" value="10"/><br/>
        <label>e1:</label><input name="e1" type="number" step="0.000001" value="0.001"/><br/>
        <label>e2:</label><input name="e2" type="number" step="0.000001" value="0.0001"/><br/>
        <button type="submit">Compute 1</button>
    </fieldset>
</form>

<form method="post" action="<%=request.getContextPath()%>/app/tabulate">
    <fieldset>
        <legend>Task 2</legend>
        <label>a (start):</label><input name="a" type="number" step="0.001" value="-0.9"/><br/>
        <label>b (end):</label><input name="b" type="number" step="0.001" value="0.9"/><br/>
        <label>h (step):</label><input name="h" type="number" step="0.001" value="0.1"/><br/>
        <label>n (approx terms):</label><input name="n" type="number" value="10"/><br/>
        <button type="submit">Tabulate 2</button>
    </fieldset>
</form>

<p class="note">Note: the series converges only for |x| &lt; R (here R = 1).</p>
</body>
</html>
