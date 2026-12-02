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

import java.util.Arrays;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.paris.lutece.test.LuteceTestCase;
import jakarta.inject.Inject;

/**
 * Tests of the writing of the breadcrumb accordion configuration
 */
public class BreadcrumbAccordionConfigDAOTest extends LuteceTestCase
{
    private static final int ID_FORM = 987654;

    @Inject
    private IBreadcrumbAccordionConfigDAO _dao;

    /**
     * Creates the table of the module forms-breadcrumbaccordion
     */
    @BeforeEach
    public void createTable( )
    {
        BreadcrumbAccordionTestTable.create( );
    }

    /**
     * Removes the rows of the test
     */
    @AfterEach
    public void removeRows( )
    {
        BreadcrumbAccordionTestTable.delete( ID_FORM );
    }

    /**
     * Every step is written, numbered from 1 in the order given
     */
    @Test
    public void testInsertNumbersStepsInOrder( )
    {
        _dao.insert( ID_FORM, Arrays.asList( 30, 10, 20 ), BreadcrumbAccordionTestTable.getPlugin( ) );

        assertEquals( Arrays.asList( "30:1", "10:2", "20:3" ), BreadcrumbAccordionTestTable.select( ID_FORM ) );
    }

    /**
     * Inserting again replaces the configuration rather than failing on the rows already there
     */
    @Test
    public void testInsertReplacesConfiguration( )
    {
        _dao.insert( ID_FORM, Arrays.asList( 10, 20 ), BreadcrumbAccordionTestTable.getPlugin( ) );
        _dao.insert( ID_FORM, Arrays.asList( 20, 40 ), BreadcrumbAccordionTestTable.getPlugin( ) );

        assertEquals( Arrays.asList( "20:1", "40:2" ), BreadcrumbAccordionTestTable.select( ID_FORM ) );
    }
}
