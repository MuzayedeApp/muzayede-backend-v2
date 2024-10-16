package com.cengo.muzayedebackendv2.repository.spec;

import com.cengo.muzayedebackendv2.util.rsql.JpaRSQLConverter;
import cz.jirutka.rsql.parser.ast.Node;
import cz.jirutka.rsql.parser.RSQLParser;
import org.springframework.data.jpa.domain.Specification;

import static com.cengo.muzayedebackendv2.repository.spec.NoOpSpec.noOpSpec;


public abstract class RSQLSpecification {

    public static <T> Specification<T> convertToSpec(final String rsqlFilter) {
        if(rsqlFilter == null || rsqlFilter.isEmpty()) return noOpSpec();
        return (root, query, cb) -> {
            Node rsql = new RSQLParser().parse(rsqlFilter);
            return rsql.accept(new JpaRSQLConverter(cb), root);
        };
    }
}