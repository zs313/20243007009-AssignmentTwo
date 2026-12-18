package nz.ac.waikato.whackamole;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;
import java.util.Objects;

final class LeaderboardAdapter extends ArrayAdapter<Player> {
    private final LayoutInflater inflater;

    LeaderboardAdapter(Context context, List<Player> players) {
        super(context, R.layout.leaderboard_row, players);
        inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = inflater.inflate(R.layout.leaderboard_row, parent, false);
            row.setTag(new RowViews(row.findViewById(R.id.iv_leaderboard_avatar),
                    row.findViewById(R.id.tv_leaderboard_name),
                    row.findViewById(R.id.tv_leaderboard_score)));
        }

        RowViews views = (RowViews) row.getTag();
        Player player = Objects.requireNonNull(getItem(position));
        views.avatar().setImageDrawable(player.getPlayerAvatar());
        views.name().setText(getContext().getString(
                R.string.leaderboard_name, player.getPlayerName()));
        views.score().setText(getContext().getString(
                R.string.leaderboard_points, player.getPlayerScore()));
        return row;
    }

    private record RowViews(ImageView avatar, TextView name, TextView score) {}
}
