/*
 * Copyright (c) 2002-2026, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */
package fr.paris.lutece.plugins.forms.modules.wizard.service;

import fr.paris.lutece.plugins.forms.modules.wizard.business.BreadcrumbAccordionTestTable;
import fr.paris.lutece.portal.service.plugin.Plugin;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;

/**
 * Breadcrumb accordion configuration of the tests, standing for the module forms-breadcrumbaccordion: disabled unless the test enables it, and then
 * writing to the table the test creates
 */
@ApplicationScoped
@Alternative
@Priority( 1 )
public class TestBreadcrumbAccordionConfigService extends BreadcrumbAccordionConfigService
{
    private boolean _bModuleEnabled;

    /**
     * @param bModuleEnabled
     *            true to act as if the module forms-breadcrumbaccordion were enabled
     */
    public void setModuleEnabled( boolean bModuleEnabled )
    {
        _bModuleEnabled = bModuleEnabled;
    }

    @Override
    protected boolean isModuleEnabled( )
    {
        return _bModuleEnabled;
    }

    @Override
    protected Plugin getPlugin( )
    {
        return BreadcrumbAccordionTestTable.getPlugin( );
    }
}
