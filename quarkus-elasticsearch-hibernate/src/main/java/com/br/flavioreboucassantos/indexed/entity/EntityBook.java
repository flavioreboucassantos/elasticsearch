package com.br.flavioreboucassantos.indexed.entity;

import org.hibernate.search.engine.backend.types.Sortable;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.FullTextField;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.Indexed;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.KeywordField;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "book")
@Indexed // Indica que esta entidade será indexada no Elasticsearch
public class EntityBook extends PanacheEntityBase {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_book")
	public long idBook;

	@FullTextField(name = "title") // Define que este campo terá busca de texto completo
	@KeywordField(name = "title_sort", sortable = Sortable.YES)
	@Column(name = "title")
	public String title;

	@Column(name = "autor")
	public String autor;

}
