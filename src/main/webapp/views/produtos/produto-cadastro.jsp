<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilos.css">
		<title>Manutenção de Produtos</title>
	</head>
	<body>
		<form action="${produto == null ? 'novo' : 'update'}" method="post">
			<input type="hidden" name="idProduto" value="${produto.getIdProduto()}">
			Descrição: <input type="text" name="nomeProduto" value="${produto.getNomeProduto()}">
			Quantidade: <input type="text" name="qtdProduto" value="${produto.getQtdProduto()}">
			Valor: <input type="text" name="valorProduto" value="${produto.getValorProduto()}">
			
			<input type="submit" value="Salvar">
			<input type="button" value="Cancelar" onClick="window.location.href='listar';" />
		</form>
	</body>
</html>