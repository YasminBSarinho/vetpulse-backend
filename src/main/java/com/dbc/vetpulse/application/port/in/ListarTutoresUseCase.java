package com.dbc.vetpulse.application.port.in;

import com.dbc.vetpulse.application.dto.BuscarTutorOutput;
import com.dbc.vetpulse.application.dto.PageOutput;
import com.dbc.vetpulse.application.dto.PageQuery;

public interface ListarTutoresUseCase {
    PageOutput<BuscarTutorOutput> executar(PageQuery pageQuery);
}
