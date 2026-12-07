package com.simdev.mybatis.mapper;

import com.simdev.mybatis.model.Produit;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

/**
 * Mapper MyBatis : une interface, des annotations SQL. MyBatis génère
 * l'implémentation. Chaque #{...} est un paramètre lié, jamais de concaténation.
 */
@Mapper
public interface ProduitMapper {

    @Insert("INSERT INTO produit (nom, prix) VALUES (#{nom}, #{prix})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int inserer(Produit produit);

    @Select("SELECT id, nom, prix FROM produit WHERE id = #{id}")
    Produit trouver(Long id);

    @Select("SELECT id, nom, prix FROM produit ORDER BY prix")
    List<Produit> lister();

    @Delete("DELETE FROM produit WHERE id = #{id}")
    int supprimer(Long id);
}
