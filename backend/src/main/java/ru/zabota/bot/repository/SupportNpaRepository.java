package ru.zabota.bot.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;
import ru.zabota.bot.entity.SupportNpa;
import ru.zabota.bot.entity.id.SupportNpaId;

/*
 * Репозиторий для работы с сущностью SupportNpa.
 *
 * Использует составной идентификатор SupportNpaId.
 */
public interface SupportNpaRepository extends JpaRepository<SupportNpa, SupportNpaId> {

    @Override
    @EntityGraph(attributePaths = "npa")
    List<SupportNpa> findAll();

    @EntityGraph(attributePaths = "npa")
    List<SupportNpa> findAllBySupport_SupportId(UUID supportId);
}
