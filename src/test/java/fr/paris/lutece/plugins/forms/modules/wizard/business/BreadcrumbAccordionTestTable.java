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
package fr.paris.lutece.plugins.forms.modules.wizard.business;

import java.util.ArrayList;
import java.util.List;

import fr.paris.lutece.portal.service.plugin.Plugin;
import fr.paris.lutece.portal.service.plugin.PluginService;
import fr.paris.lutece.util.sql.DAOUtil;

/**
 * The table of the module forms-breadcrumbaccordion, absent from the test database: created as that module creates it, in the pool of forms
 */
public final class BreadcrumbAccordionTestTable
{
    private static final String SQL_CREATE_TABLE = "CREATE TABLE IF NOT EXISTS forms_breadcrumbaccordion_config_item ( id_form INT DEFAULT 0 NOT NULL, "
            + "id_step INT DEFAULT 0 NOT NULL, position INT DEFAULT 0 NOT NULL, PRIMARY KEY ( id_form, id_step ) )";
    private static final String SQL_SELECT = "SELECT id_step, position FROM forms_breadcrumbaccordion_config_item WHERE id_form = ? ORDER BY position";
    private static final String SQL_DELETE = "DELETE FROM forms_breadcrumbaccordion_config_item WHERE id_form = ?";

    private BreadcrumbAccordionTestTable( )
    {
    }

    /**
     * @return the plugin whose pool holds the table in the tests
     */
    public static Plugin getPlugin( )
    {
        return PluginService.getPlugin( "forms" );
    }

    /**
     * Creates the table if it is not there yet
     */
    public static void create( )
    {
        try ( DAOUtil daoUtil = new DAOUtil( SQL_CREATE_TABLE, getPlugin( ) ) )
        {
            daoUtil.executeUpdate( );
        }
    }

    /**
     * @param nIdForm
     *            the form
     * @return the configuration of the form, as "idStep:position" in the order of the positions
     */
    public static List<String> select( int nIdForm )
    {
        List<String> listItems = new ArrayList<>( );
        try ( DAOUtil daoUtil = new DAOUtil( SQL_SELECT, getPlugin( ) ) )
        {
            daoUtil.setInt( 1, nIdForm );
            daoUtil.executeQuery( );
            while ( daoUtil.next( ) )
            {
                listItems.add( daoUtil.getInt( 1 ) + ":" + daoUtil.getInt( 2 ) );
            }
        }
        return listItems;
    }

    /**
     * @param nIdForm
     *            the form whose configuration is removed
     */
    public static void delete( int nIdForm )
    {
        try ( DAOUtil daoUtil = new DAOUtil( SQL_DELETE, getPlugin( ) ) )
        {
            daoUtil.setInt( 1, nIdForm );
            daoUtil.executeUpdate( );
        }
    }
}
