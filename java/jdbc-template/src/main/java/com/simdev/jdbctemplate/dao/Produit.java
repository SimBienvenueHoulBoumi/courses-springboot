package com.simdev.jdbctemplate.dao;

import java.math.BigDecimal;

/** Simple objet de transfert : JDBC ne connaît pas d'entités ni de proxies. */
public record Produit(Long id, String nom, BigDecimal prix) {
}
