"""AIS Counter's own user-data parts (ais_batches, ais_folders, ais_results,
ais_measurements, ais_trash) are the team's shared data: they stay behind when
an account is moved, and deleting the moved account leaves them in place."""
from __future__ import annotations

from app.core import db
from app.models import ais , users
from app.tests import test_account_move

AIS_PARTS = ( "ais_batches" , "ais_folders" , "ais_results" , "ais_measurements" , "ais_trash" )


class TeamDataStaysBehind( test_account_move.MoveCase ):
    def test_a_move_takes_none_of_the_teams_data_and_the_delete_leaves_it( self ) -> None:
        batch = ais.new_batch( self.store , "Plate 1" , "upload" , self.alice.id )
        folder = ais.create_folder( self.store , "Week 1" , None , self.alice.id )

        status , reply = self.move( self.alice.id )
        self.assertEqual( status , 200 , reply )
        self.assertTrue( reply[ "source_deleted" ] )

        # Every AIS part is listed as left behind, none was carried.
        left_behind = { each[ "name" ] for each in reply[ "not_transferred" ] }
        self.assertTrue( set( AIS_PARTS ) <= left_behind , reply )
        carried = { each[ "name" ] for each in reply[ "parts" ] }
        self.assertFalse( set( AIS_PARTS ) & carried , reply )

        # The target got none of it; the source still has all of it, with the
        # account that made it shown as a missing user.
        self.assertEqual( self.target.all( db.BUCKET_AIS_BATCHES ) , [] )
        self.assertEqual( self.target.all( db.BUCKET_AIS_FOLDERS ) , [] )
        self.assertIsNone( users.get_user( self.store , self.alice.id ) )
        self.assertEqual( self.store.get( db.BUCKET_AIS_BATCHES , batch[ "id" ] )[ "created_by" ] , self.alice.id )
        self.assertEqual( self.store.get( db.BUCKET_AIS_FOLDERS , folder[ "id" ] )[ "created_by" ] , self.alice.id )
