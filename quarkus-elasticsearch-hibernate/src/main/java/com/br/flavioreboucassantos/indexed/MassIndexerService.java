package com.br.flavioreboucassantos.indexed;

import org.hibernate.search.mapper.orm.session.SearchSession;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MassIndexerService {

	@Inject
	SearchSession searchSession;

	@Transactional // A anotação @Transactional é importante
	public void indexExistingData(@Observes StartupEvent event) throws InterruptedException {

		System.out.println("\n::: indexExistingData :::\n");

		// Inicia o processo de indexação em massa para todas as entidades indexadas
		searchSession.massIndexer()
				.startAndWait(); // startAndWait() bloqueia até a indexação terminar
	}
}
