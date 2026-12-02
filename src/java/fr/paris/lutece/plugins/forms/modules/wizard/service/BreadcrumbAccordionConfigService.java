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

import java.util.List;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import fr.paris.lutece.plugins.forms.modules.wizard.business.BreadcrumbAccordionConfigHome;
import fr.paris.lutece.portal.service.plugin.Plugin;
import fr.paris.lutece.portal.service.plugin.PluginService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Creates the configuration of the breadcrumb accordion (module forms-breadcrumbaccordion) of the forms created by the wizard. This module does not
 * depend on forms-breadcrumbaccordion: without it, or with it disabled, nothing is written.
 */
@ApplicationScoped
public class BreadcrumbAccordionConfigService
{
    /** The name of the module forms-breadcrumbaccordion */
    public static final String PLUGIN_NAME = "forms-breadcrumbaccordion";

    @Inject
    @ConfigProperty( name = "forms-breadcrumbaccordion.breadcrumbAccordion.beanName", defaultValue = "forms-breadcrumbaccordion.breadcrumbAccordion" )
    private String _strBreadcrumbAccordionName;

    /**
     * Tells whether a form with this breadcrumb needs the configuration of the breadcrumb accordion: the breadcrumb is the accordion and its module is
     * enabled
     *
     * @param strBreadcrumbName
     *            the breadcrumb of the form
     * @return true if the configuration must be created
     */
    public boolean isBreadcrumbAccordion( String strBreadcrumbName )
    {
        return _strBreadcrumbAccordionName.equals( strBreadcrumbName ) && isModuleEnabled( );
    }

    /**
     * Creates the configuration of the breadcrumb accordion of a form: every step, to complete in the given order
     *
     * @param nIdForm
     *            the form
     * @param listIdSteps
     *            the steps of the form, in the order of the transitions
     */
    public void create( int nIdForm, List<Integer> listIdSteps )
    {
        BreadcrumbAccordionConfigHome.create( nIdForm, listIdSteps, getPlugin( ) );
    }

    /**
     * @return true if the module forms-breadcrumbaccordion is installed and enabled
     */
    protected boolean isModuleEnabled( )
    {
        return PluginService.isPluginEnable( PLUGIN_NAME );
    }

    /**
     * @return the module forms-breadcrumbaccordion, whose pool holds the configuration
     */
    protected Plugin getPlugin( )
    {
        return PluginService.getPlugin( PLUGIN_NAME );
    }
}
