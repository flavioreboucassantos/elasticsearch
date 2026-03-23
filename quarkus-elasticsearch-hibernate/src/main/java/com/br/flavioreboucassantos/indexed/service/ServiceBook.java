package com.br.flavioreboucassantos.indexed.service;

import java.util.List;

import org.hibernate.search.mapper.orm.session.SearchSession;
import org.jboss.resteasy.reactive.RestQuery;

import com.br.flavioreboucassantos.indexed.entity.EntityBook;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/books")
public class ServiceBook {

	@Inject
	SearchSession searchSession;

	@GET
	@Path("/search")
	public List<EntityBook> buscar(@RestQuery String title) {
		if (title == null || title.trim().isEmpty()) {
			return searchSession
					.search(EntityBook.class)
					.where(f -> f.matchAll()) // Define que queremos todos os registros
					.sort(f -> f.field("title_sort").asc())
					.fetchAllHits(); // Executa e traz tudo
		} else {
//			return searchSession
//					.search(EntityBook.class)
//					.where(f -> f.match().field("title").matching(title).fuzzy(2)) // Opcional: aceita 2 erros de digitação (limite)
//
//					.sort(f -> f.field("title_sort").asc())
//					.fetchHits(20); // Retorna os 20 melhores resultados

			return searchSession
					.search(EntityBook.class)
					.where(f -> f.wildcard().field("title").matching("*" + title + "*")) // enabling partial string matching
					.sort(f -> f.field("title_sort").asc())
					.fetchHits(20);
		}
	}

}
