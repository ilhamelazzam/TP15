package com.example.banque_service.exception;

import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.stereotype.Component;
import graphql.GraphqlErrorBuilder;

@Component
public class GraphQLExceptionHandler extends DataFetcherExceptionResolverAdapter {

    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        // On construit un objet GraphQLError avec le message de l'exception
        return GraphqlErrorBuilder.newError(env)
                .message(ex.getMessage())
                .build();
    }
}
